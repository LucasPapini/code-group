package br.com.code.group.service;

import br.com.code.group.controller.ProjetoController;
import br.com.code.group.dto.AlocacaoCreateRequestDTO;
import br.com.code.group.dto.AlocacaoEncerrarRequestDTO;
import br.com.code.group.dto.AlocacaoResponseDTO;
import br.com.code.group.entity.AlocacaoProjetoMembro;
import br.com.code.group.entity.Membro;
import br.com.code.group.entity.Projeto;
import br.com.code.group.entity.enums.AtribuicaoMembro;
import br.com.code.group.entity.enums.StatusProjeto;
import br.com.code.group.repository.AlocacaoProjetoMembroRepository;
import br.com.code.group.repository.MembroRepository;
import br.com.code.group.repository.ProjetoRepository;
import br.com.code.group.service.exceptions.BusinessException;
import br.com.code.group.service.exceptions.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class AlocacaoProjetoMembroService {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private AlocacaoProjetoMembroRepository repository;

    @Autowired
    private ProjetoRepository projetoRepository;

    @Autowired
    private MembroRepository membroRepository;

    /**
     * CRUD
     * Funções básicas do CRUD para a entidade.
     * criar, listar, buscar por id, atualizar e excluir
     */
    @Transactional(readOnly = true)
    public Page<AlocacaoResponseDTO> findAll(Pageable pageable) {
        logger.info("[SERVICE][METHOD::findAll] || Iniciando a consulta na camada doamin ...");
        Page<AlocacaoProjetoMembro> result = repository.findAll(pageable);
        logger.info("[SERVICE][METHOD::findAll] || Consulta realizada, DTO populado retornado dados páginados...");
        return result.map(x -> new AlocacaoResponseDTO(x));
    }

    @Transactional
    public AlocacaoResponseDTO insert(Long projetoId, AlocacaoCreateRequestDTO dto) {
        logger.info("[SERVICE][METHOD::insert] || Iniciando a alocação do projeto...");

        logger.info("[SERVICE][METHOD::insert] || O projeto existe? id:{}", projetoId);
        Projeto projeto = projetoRepository.findById(projetoId).orElseThrow(() -> new ResourceNotFoundException("Não foi possivel localizar projeto informado!"));

        logger.info("[SERVICE][METHOD::insert] || O membro existe?...");
        Membro membro = membroRepository.findById(dto.getMembroId()).orElseThrow(() -> new ResourceNotFoundException("Não foi possivel localizar o Membro informado!"));


        logger.info("[SERVICE][METHOD::insert] || Apenas membro com atribuição FUNCIONARIO pode ser alocado...");
        if (!AtribuicaoMembro.FUNCIONARIO.equals(membro.getAtribuicao())) {
            throw new BusinessException("O membro informado não possui atribuição de FUNCIONARIO.");
        }

        logger.info("[SERVICE][METHOD::insert] || O projeto não pode ter mais de 10 membros alocados...");
        // projeto.getAlocacoes().size() >= 10
        long membroAtivosNoProjetos = projeto.getAlocacoes().stream().filter(this::alocacaoEstaAtiva).count();
        if (membroAtivosNoProjetos >= 10) {
            throw new BusinessException("O número de membros alocados para esse projeto já atingiu o limite máximo de 10 membros.");
        }

        logger.info("[SERVICE][METHOD::insert] || O membro não pode estar alocado em mais de 3 projetos simultaneamente com status diferente de: -ENCERRADO | -CANCELADO ");
        validaProjetoAtuaisDoMembroInformado(membro);

        logger.info("[SERVICE][METHOD::insert] || Um mesmo membro não deve ser alocado duas vezes no mesmo projeto ativo...");
        validaDuplicidadeAlocacao(projeto, membro);

        AlocacaoProjetoMembro entity = new AlocacaoProjetoMembro();
        entity.setProjeto(projeto);
        entity.setMembro(membro);
        entity.setDataInicio(dto.getDataInicio());
        entity.setDataFim(dto.getDataFim());

        entity = repository.save(entity);

        return new AlocacaoResponseDTO(entity);
    }

    @Transactional
    public AlocacaoResponseDTO findById(Long id) {
        logger.info("[SERVICE][METHOD::findById] || Iniciando a consulta na camada doamin ...");
        //AlocacaoProjetoMembro alocacaoProjetoMembro = repository.findById(id);
        AlocacaoProjetoMembro alocacaoProjetoMembro = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foi possível localizar a alocação informada. ID: " + id));
        logger.info("[SERVICE][METHOD::findById] || Consulta realizada, DTO populado retornado dados...");
        return new AlocacaoResponseDTO(alocacaoProjetoMembro);
    }

    @Transactional
    public AlocacaoResponseDTO encerrar(Long projetoId, Long id, AlocacaoEncerrarRequestDTO dto) {
        logger.info("[SERVICE][METHOD::encerrar] || Iniciando encerramento da alocação ID: {} do projeto ID: {}", id, projetoId);

        Projeto projeto = projetoRepository.findById(projetoId).orElseThrow(() -> new ResourceNotFoundException("Não foi possível localizar o projeto informado. ID: " + projetoId));

        AlocacaoProjetoMembro entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foi possível localizar a alocação informada. ID: " + id));

        if (!entity.getProjeto().getId().equals(projeto.getId())) {
            throw new BusinessException("A alocação informada não pertence ao projeto informado.");
        }

        if (!alocacaoEstaAtiva(entity)) {
            throw new BusinessException("A alocação informada já está encerrada.");
        }

        if (dto.getDataFim().isBefore(entity.getDataInicio())) {
            throw new BusinessException("A data de encerramento não pode ser anterior à data de início da alocação.");
        }

        long membrosAtivos = projeto.getAlocacoes().stream().filter(this::alocacaoEstaAtiva).count();

        if (membrosAtivos <= 1) {
            throw new BusinessException("O projeto deve possuir no mínimo 1 membro alocado ativo.");
        }

        entity.setDataFim(dto.getDataFim());
        entity = repository.save(entity);

        logger.info("[SERVICE][METHOD::encerrar] || Alocação encerrada com sucesso. ID: {}", id);

        return new AlocacaoResponseDTO(entity);
    }


    private void validaDuplicidadeAlocacao(Projeto projeto, Membro membro) {
        boolean jaAlocado = projeto.getAlocacoes().stream().filter(this::alocacaoEstaAtiva).anyMatch(alocacao -> alocacao.getMembro().getId().equals(membro.getId()));

        if (jaAlocado) {
            throw new BusinessException("O membro informado já está alocado neste projeto.");
        }
    }

    private boolean alocacaoEstaAtiva(AlocacaoProjetoMembro alocacao) {
        return alocacao.getDataFim() == null || alocacao.getDataFim().isAfter(LocalDate.now());
    }

    private void validaProjetoAtuaisDoMembroInformado(Membro membro) {
        long projetosAtivos = membro.getAlocacoes().stream()
                .filter(alocacao -> {
                    StatusProjeto status = alocacao.getProjeto().getStatus();
                    return status != StatusProjeto.ENCERRADO && status != StatusProjeto.CANCELADO;
                })
                .count();
        if (projetosAtivos >= 3) {
            throw new BusinessException("O membro informado já está alocado em 3 projetos ativos simultaneamente.");
        }
    }

}

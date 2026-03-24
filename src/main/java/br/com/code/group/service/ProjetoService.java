package br.com.code.group.service;


import br.com.code.group.controller.ProjetoController;
import br.com.code.group.dto.*;
import br.com.code.group.entity.Membro;
import br.com.code.group.entity.Projeto;
import br.com.code.group.entity.enums.AtribuicaoMembro;
import br.com.code.group.entity.enums.StatusProjeto;
import br.com.code.group.repository.MembroRepository;
import br.com.code.group.repository.ProjetoRepository;
import br.com.code.group.service.exceptions.BusinessException;
import br.com.code.group.service.exceptions.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProjetoService {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private ProjetoRepository repository;

    @Autowired
    private MembroRepository membroRepository;

    /**
     * CRUD
     * Funções básicas do CRUD para a entidade.
     * criar, listar, buscar por id, atualizar e excluir
     */
    @Transactional(readOnly = true)
    public Page<ProjetoListResponseDTO> findAll(Pageable pageable) {
        logger.info("[SERVICE][METHOD::findAll] || Iniciando a consulta na camada doamin ...");
        Page<Projeto> result = repository.findAll(pageable);
        logger.info("[SERVICE][METHOD::findAll] || Consulta realizada, DTO populado retornado dados páginados...");
        return result.map(x -> new ProjetoListResponseDTO(x));
    }

    @Transactional(readOnly = true)
    public ProjetoListResponseDTO findById(Long id) {
        logger.info("[SERVICE][METHOD::findById] || Iniciando a consulta na camada doamin ...");
        Projeto projeto = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não foi possivel localizar o projeto com o id informado. ID: " + id));
        logger.info("[SERVICE][METHOD::findById] || Consulta realizada, DTO populado retornado dados...");
        return new ProjetoListResponseDTO(projeto);
    }

    @Transactional
    public ProjetoResponseDTO insert(ProjetoCreateRequestDTO dto) {
        logger.info("[SERVICE][METHOD::insert] || Iniciando a criação do porjeto...");

        logger.info("[SERVICE][METHOD::insert] || Instanciando a entidade...");
        // Instancia a entidade
        Projeto entity = new Projeto();

        logger.info("[SERVICE][METHOD::insert] || Cópiando DTO para  entidade...");
        // Copia os dados para entidade
        copyDtoToEntity(dto, entity);


        logger.info("[SERVICE][METHOD::insert] || Verificando se o membro informado existe...");
        // Verificar se o Gerente existe
        Membro membro = membroRepository.findById(dto.getGerenteResponsavelId())
                .orElseThrow(() -> new ResourceNotFoundException("Não foi possivel localizar o responsavel pelo projeto informado!"));

        logger.info("[SERVICE][METHOD::insert] || Verificando se o membro informado tem o nivel de GERENTE...");
        // Verificar se é GERENTE
        if (!membro.getAtribuicao().equals(AtribuicaoMembro.GERENTE)) {
            throw new BusinessException("O membro informado não possui atribuição de GERENTE.");
        }

        logger.info("[SERVICE][METHOD::insert] || Adicionando o GERENTE ao objeto do Projeto...");
        // Adicioanndo responsavel ao projeto
        entity.setGerenteResponsavel(membro);

        logger.info("[SERVICE][METHOD::insert] || Calculando risco do projeto...");
        entity.setClassificacaoRisco(entity.getClassificacaoRisco());

        logger.info("[SERVICE][METHOD::insert] || Salvando Projeto...");
        // Salvando o projeto
        entity = repository.save(entity);

        logger.info("[SERVICE][METHOD::insert] || Print Projeto..." + entity.toString());
        return new ProjetoResponseDTO(entity);

    }

    @Transactional
    public ProjetoResponseDTO update(Long id, ProjetoUpdateRequestDTO dto) {

        logger.info("[SERVICE][METHOD::update] || Atualizando projeto com o ID: {}", id);

        Projeto entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não foi possivel localizar o projeto com o id informado. ID: " + id));


        validaDatas(dto);

        // Verificar se o Gerente existe
        Membro membro = membroRepository.findById(dto.getGerenteResponsavelId())
                .orElseThrow(() -> new ResourceNotFoundException("Não foi possivel localizar o responsavel pelo projeto informado!"));

        // Verificar se é GERENTE
        if (!membro.getAtribuicao().equals(AtribuicaoMembro.GERENTE)) {
            throw new BusinessException("O membro informado não possui atribuição de GERENTE.");
        }

        // Usando método auxiliar para craiar objeto para ser atualizado
        copyUpdateDtoToEntity(dto, entity);

        // Adicioanndo responsavel ao projeto
        entity.setGerenteResponsavel(membro);

        logger.info("[SERVICE][METHOD::insert] || Calculando risco do projeto...");
        entity.setClassificacaoRisco(entity.getClassificacaoRisco());


        entity = repository.save(entity);

        return new ProjetoResponseDTO(entity);
    }

    @Transactional
    public void delete(Long id) {
        logger.info("[SERVICE][METHOD::delete] || Deletando um projeto...");
        Projeto entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Projeto não encontrado. ID: " + id));

        if (!entity.podeserExcluido()) {
            throw new BusinessException("O projeto não pode ser excluído com o status atual: " + entity.getStatus());
        }

        repository.delete(entity);
    }

    public ProjetoResponseDTO updateStatus(Long id, ProjetoStatusUpdateRequestDTO dto) {
        logger.info("[SERVICE][METHOD::updateStatus] || Iniciando atualização de status do projeto ID: {}", id);

        Projeto entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
                "Não foi possível localizar o projeto informado. ID: " + id
        ));

        StatusProjeto statusAtual = entity.getStatus();
        StatusProjeto novoStatus = dto.getStatus();

        logger.info("[SERVICE][METHOD::updateStatus] || Status atual: {} | Novo status: {}", statusAtual, novoStatus);

        validarTransicaoStatus(statusAtual, novoStatus);

        entity.setStatus(novoStatus);
        entity = repository.save(entity);

        logger.info("[SERVICE][METHOD::updateStatus] || Status atualizado com sucesso para o projeto ID: {}", id);

        return new ProjetoResponseDTO(entity);

    }

    private void validarTransicaoStatus(StatusProjeto statusAtual, StatusProjeto novoStatus) {
        if (novoStatus == null) {
            throw new BusinessException("O novo status informado é inválido.");
        }

        if (statusAtual == novoStatus) {
            throw new BusinessException("O projeto já se encontra no status informado.");
        }

        // CANCELADO pode ser aplicado a qualquer momento
        if (novoStatus == StatusProjeto.CANCELADO) {
            return;
        }

        switch (statusAtual) {
            case EM_ANALISE:
                if (novoStatus != StatusProjeto.ANALISE_REALIZADA) {
                    throw new BusinessException("Transição inválida: de EM ANALISE só é permitido ir para ANALISE REALIZADA ou CANCELADO.");
                }
                break;

            case ANALISE_REALIZADA:
                if (novoStatus != StatusProjeto.ANALISE_APROVADA) {
                    throw new BusinessException("Transição inválida: de ANALISE REALIZADA só é permitido ir para ANALISE APROVADA ou CANCELADO.");
                }
                break;

            case ANALISE_APROVADA:
                if (novoStatus != StatusProjeto.INICIADO) {
                    throw new BusinessException("Transição inválida: de ANALISE APROVADA só é permitido ir para INICIADO ou CANCELADO.");
                }
                break;

            case INICIADO:
                if (novoStatus != StatusProjeto.PLANEJADO) {
                    throw new BusinessException("Transição inválida: de INICIADO só é permitido ir para PLANEJADO ou CANCELADO.");
                }
                break;

            case PLANEJADO:
                if (novoStatus != StatusProjeto.EM_ANDAMENTO) {
                    throw new BusinessException("Transição inválida: de PLANEJADO só é permitido ir para EM_ANDAMENTO ou CANCELADO.");
                }
                break;

            case EM_ANDAMENTO:
                if (novoStatus != StatusProjeto.ENCERRADO) {
                    throw new BusinessException("Transição inválida: de EM ANDAMENTO só é permitido ir para ENCERRADO ou CANCELADO.");
                }
                break;

            case ENCERRADO:
                throw new BusinessException("Projetos com status ENCERRADO não podem ter o status alterado.");

            case CANCELADO:
                throw new BusinessException("Projetos com status CANCELADO não podem ter o status alterado.");

            default:
                throw new BusinessException("Status atual do projeto é inválido.");
        }
    }

    private void validaDatas(ProjetoUpdateRequestDTO dto) {
        if (dto.getPrevisaoTermino().isBefore(dto.getDataInicio())) {
            throw new BusinessException("A previsão de término não pode ser anterior à data de início.");
        }

        if (dto.getDataRealTermino() != null && dto.getDataRealTermino().isBefore(dto.getDataInicio())) {
            throw new BusinessException("A data real de término não pode ser anterior à data de início.");
        }
    }

    private void copyDtoToEntity(ProjetoCreateRequestDTO dto, Projeto entity) {
        entity.setNome(dto.getNome());
        entity.setDataInicio(dto.getDataInicio());
        entity.setPrevisaoTermino(dto.getPrevisaoTermino());
        entity.setOrcamentoTotal(dto.getOrcamentoTotal());
        entity.setDescricao(dto.getDescricao());
        entity.setStatus(StatusProjeto.EM_ANALISE);
    }

    private void copyUpdateDtoToEntity(ProjetoUpdateRequestDTO dto, Projeto entity) {
        entity.setNome(dto.getNome());
        entity.setDataInicio(dto.getDataInicio());
        entity.setPrevisaoTermino(dto.getPrevisaoTermino());
        entity.setDataRealTermino(dto.getDataRealTermino());
        entity.setOrcamentoTotal(dto.getOrcamentoTotal());
        entity.setDescricao(dto.getDescricao());
    }
}

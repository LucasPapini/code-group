package br.com.code.group.service;

import br.com.code.group.client.MembroClient;
import br.com.code.group.controller.ProjetoController;
import br.com.code.group.dto.MembroCreateRequestDTO;
import br.com.code.group.dto.MembroResponseDTO;
import br.com.code.group.entity.Membro;
import br.com.code.group.repository.MembroRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MembroService {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private MembroRepository repository;

    @Autowired
    private MembroClient membroClient;

    @Transactional
    public MembroResponseDTO create(MembroCreateRequestDTO dto){
        logger.info("[SERVICE][METHOD::create] || Iniciando a CRIAÇÃO DE USUARIO ...");

        logger.info("[SERVICE][METHOD::create] || Instanciando o DTO de crfiacao de usuario MembroCreateRequestDTO...");
        MembroCreateRequestDTO externalRequest = new MembroCreateRequestDTO(dto.getNome(), dto.getAtribuicao());

        logger.info("[SERVICE][METHOD::create] || Instanciando o DTO de resposta do usuario externalResponse...");
        MembroResponseDTO externalResponse = membroClient.create(externalRequest);

        logger.info("[SERVICE][METHOD::create] || Instanciando o objeto do Membro...");
        Membro entity = new Membro();

        logger.info("[SERVICE][METHOD::create] || Setando valores no objeto (entidade) Membro...");
        entity.setNome(externalResponse.getNome());
        entity.setAtribuicao(externalResponse.getAtribuicao());

        logger.info("[SERVICE][METHOD::create] || Salvando os valores  Membro...");
        entity = repository.save(entity);

        return new MembroResponseDTO(entity);
    }
}

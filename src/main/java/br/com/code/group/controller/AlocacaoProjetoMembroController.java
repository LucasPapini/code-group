package br.com.code.group.controller;

import br.com.code.group.controller.docs.AlocacaoProjetoMembroControllerDocs;
import br.com.code.group.dto.AlocacaoCreateRequestDTO;
import br.com.code.group.dto.AlocacaoEncerrarRequestDTO;
import br.com.code.group.dto.AlocacaoResponseDTO;
import br.com.code.group.service.AlocacaoProjetoMembroService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/projetos/{projetoId}/alocacoes")
public class AlocacaoProjetoMembroController implements AlocacaoProjetoMembroControllerDocs {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private AlocacaoProjetoMembroService service;

    @GetMapping
    public ResponseEntity<Page<AlocacaoResponseDTO>> findAll(@ParameterObject Pageable pageable) {
        logger.info("[CONTROLLER][METHOD::findAll] || Iniciando a Listagem de todos os Projetos Alocados ...");
        Page<AlocacaoResponseDTO> dto = service.findAll(pageable);
        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<AlocacaoResponseDTO> findById(@PathVariable("id") Long id) {
        logger.info("[CONTROLLER][METHOD::findById] || Iniciando a Listagem de alocações por ID: " + id);
        AlocacaoResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<AlocacaoResponseDTO> create(@PathVariable("projetoId") Long projetoId, @Valid @RequestBody AlocacaoCreateRequestDTO dto) {
        logger.info("[CONTROLLER][METHOD::create] || Iniciando cadastro de alocados...");

        AlocacaoResponseDTO response = service.insert(projetoId, dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PatchMapping("/{id}/encerrar")
    public ResponseEntity<AlocacaoResponseDTO> encerrar(
            @PathVariable("projetoId") Long projetoId,
            @PathVariable("id") Long id,
            @Valid @RequestBody AlocacaoEncerrarRequestDTO dto
    ) {
        logger.info("[CONTROLLER][METHOD::encerrar] || Encerrando alocação ID: {} do projeto ID: {}", id, projetoId);
        AlocacaoResponseDTO response = service.encerrar(projetoId, id, dto);
        return ResponseEntity.ok(response);
    }
}

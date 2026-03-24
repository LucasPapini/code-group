package br.com.code.group.controller;

import br.com.code.group.controller.docs.ProjetosControllerDocs;
import br.com.code.group.dto.*;
import br.com.code.group.service.ProjetoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;


@RestController
@RequestMapping(value = "/projetos")
@Tag(name = "Projetos", description = "Endpoints para gerenciar os projetos.")
public class ProjetoController implements ProjetosControllerDocs {

    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private ProjetoService service;

    @Override
    @GetMapping
    public ResponseEntity<Page<ProjetoListResponseDTO>> findAll(@ParameterObject Pageable pageable) {
        logger.info("[CONTROLLER][METHOD::findAll] || Iniciando a Listagem de todos os Projetos ...");
        Page<ProjetoListResponseDTO> dto = service.findAll(pageable);
        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ProjetoListResponseDTO> findById(@PathVariable("id") Long id) {
        logger.info("[CONTROLLER][METHOD::findById] || Iniciando a Listagem do Projetos pelo ID: " + id);
        ProjetoListResponseDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ProjetoResponseDTO> create(@Valid @RequestBody ProjetoCreateRequestDTO dto) {
        logger.info("[CONTROLLER][METHOD::create] || Iniciando cadastro do projeto...");

        ProjetoResponseDTO response = service.insert(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ProjetoResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProjetoUpdateRequestDTO dto) {
        logger.info("[CONTROLLER][METHOD::update] || Iniciando do projeto de ID: " + id);
        ProjetoResponseDTO response = service.update(id, dto);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ProjetoResponseDTO> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody ProjetoStatusUpdateRequestDTO dto
    ) {
        ProjetoResponseDTO response = service.updateStatus(id, dto);
        return ResponseEntity.ok(response);
    }

}

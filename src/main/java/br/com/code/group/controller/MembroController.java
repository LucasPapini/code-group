package br.com.code.group.controller;

import br.com.code.group.controller.docs.MembroControllerDocs;
import br.com.code.group.dto.MembroCreateRequestDTO;
import br.com.code.group.dto.MembroResponseDTO;
import br.com.code.group.service.MembroService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/membros")
public class MembroController implements MembroControllerDocs {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private MembroService service;

    @PostMapping
    public ResponseEntity<MembroResponseDTO> create(@Valid @RequestBody MembroCreateRequestDTO dto) {
        logger.info("[CONTROLLER][METHOD::create] || Iniciando cadastro do Membro...");

        MembroResponseDTO response = service.create(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }
}

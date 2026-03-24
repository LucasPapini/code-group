package br.com.code.group.controller.docs;

import br.com.code.group.dto.MembroCreateRequestDTO;
import br.com.code.group.dto.MembroResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface MembroControllerDocs {
    @Operation(summary = "Busca um usuário",
            description = "Busca usuário na API externa (USUÁRIO ATUALMENTE 'MOCADO' NO SEED)",
            tags = {"Membro"},
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(schema = @Schema(implementation = MembroResponseDTO.class))
                    ),
                    @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
                    @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
                    @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
                    @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
                    @ApiResponse(description = "Internal Server Error", responseCode = "500", content = @Content)
            }
    )
    ResponseEntity<MembroResponseDTO> create(@Valid @RequestBody MembroCreateRequestDTO dto);
}

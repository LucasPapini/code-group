package br.com.code.group.dto;

import br.com.code.group.entity.AlocacaoProjetoMembro;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class AlocacaoCreateRequestDTO {
    @NotNull(message = "Campo membro é obrigatório")
    @Schema(example = "2")
    private Long membroId;

    @NotNull(message = "Campo dataInicio é obrigatório")
    @Schema(example = "2026-03-22")
    private LocalDate dataInicio;

    private LocalDate dataFim;

    public AlocacaoCreateRequestDTO() {
    }

    public AlocacaoCreateRequestDTO(Long membroId, LocalDate dataInicio, LocalDate dataFim) {
        this.membroId = membroId;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public AlocacaoCreateRequestDTO(AlocacaoProjetoMembro entity) {
        this.membroId = entity.getMembro().getId();
        this.dataInicio = entity.getDataInicio();
        this.dataFim = entity.getDataFim();
    }

    public @NotNull(message = "Campo membro é obrigatório") Long getMembroId() {
        return membroId;
    }

    public @NotNull(message = "Campo dataInicio é obrigatório") LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }
}

package br.com.code.group.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class AlocacaoEncerrarRequestDTO {
    @NotNull(message = "A data de encerramento é obrigatória.")
    private LocalDate dataFim;

    public AlocacaoEncerrarRequestDTO() {
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }
}

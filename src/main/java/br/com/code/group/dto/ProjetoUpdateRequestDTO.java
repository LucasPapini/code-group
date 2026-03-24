package br.com.code.group.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProjetoUpdateRequestDTO {
    @NotBlank
    @Size(min = 3, max = 80)
    @Schema(example = "Implantação do Sistema Financeiro")
    private String nome;

    @NotNull
    @Schema(example = "2026-03-22")
    private LocalDate dataInicio;

    @NotNull
    @Schema(example = "2026-06-22")
    private LocalDate previsaoTermino;

    private LocalDate dataRealTermino;

    @NotNull(message = "O orçamento total é obrigatório")
    @Positive(message = "O orçamento total deve ser maior que 0")
    @Schema(example = "95000.00")
    private BigDecimal orcamentoTotal;

    @NotBlank
    @Size(min = 10)
    @Schema(example = "Projeto para implantação de um novo sistema financeiro corporativo.")
    private String descricao;

    @NotNull
    @Schema(example = "1")
    private Long gerenteResponsavelId;

    public ProjetoUpdateRequestDTO() {
    }

    public ProjetoUpdateRequestDTO(String nome, LocalDate dataInicio, LocalDate previsaoTermino, LocalDate dataRealTermino, BigDecimal orcamentoTotal, String descricao, Long gerenteResponsavelId) {
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.previsaoTermino = previsaoTermino;
        this.dataRealTermino = dataRealTermino;
        this.orcamentoTotal = orcamentoTotal;
        this.descricao = descricao;
        this.gerenteResponsavelId = gerenteResponsavelId;
    }

    public @NotBlank @Size(min = 3, max = 80) String getNome() {
        return nome;
    }

    public @NotNull LocalDate getDataInicio() {
        return dataInicio;
    }

    public @NotNull LocalDate getPrevisaoTermino() {
        return previsaoTermino;
    }

    public LocalDate getDataRealTermino() {
        return dataRealTermino;
    }

    public @NotNull @Positive BigDecimal getOrcamentoTotal() {
        return orcamentoTotal;
    }

    public @NotBlank @Size(min = 10) String getDescricao() {
        return descricao;
    }

    public @NotNull Long getGerenteResponsavelId() {
        return gerenteResponsavelId;
    }
}

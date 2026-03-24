package br.com.code.group.dto;

import br.com.code.group.entity.Projeto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProjetoCreateRequestDTO {
    @NotBlank(message = "Campo Nome* requerido")
    @Size(min = 3, max = 80, message = "Nome precisa ter de 3 a 80 caracteres!")
    @Schema(example = "Implantação do Sistema Financeiro")
    private String nome;

    @NotNull(message = "Campo dataInicio é obrigatório")
    @Schema(example = "2026-03-22")
    private LocalDate dataInicio;
    @NotNull(message = "Campo previsaoTermino é obrigatório")
    @Schema(example = "2026-06-22")
    private LocalDate previsaoTermino;

    @NotNull(message = "Campo requerido")
    @Positive(message = "O orçamento deve ser positivo")
    @Schema(example = "95000.00")
    private BigDecimal orcamentoTotal;

    @Size(min = 10, message = "Descricao precisa ter no minimo 10 caracteres.")
    @NotBlank(message = "Campo Descrição* é requerido")
    @Schema(example = "Projeto para implantação de um novo sistema financeiro corporativo.")
    private String descricao;

    @NotNull(message = "Campo gerente responsavel é obrigatório")
    @Schema(example = "1")
    private Long gerenteResponsavelId;

    public ProjetoCreateRequestDTO() {
    }

    public ProjetoCreateRequestDTO(String nome, LocalDate dataInicio, LocalDate previsaoTermino, BigDecimal orcamentoTotal, String descricao, Long gerenteResponsavelId) {
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.previsaoTermino = previsaoTermino;
        this.orcamentoTotal = orcamentoTotal;
        this.descricao = descricao;
        this.gerenteResponsavelId = gerenteResponsavelId;
    }

    public ProjetoCreateRequestDTO(Projeto entity) {
        this.nome = entity.getNome();
        this.dataInicio = entity.getDataInicio();
        this.previsaoTermino = entity.getPrevisaoTermino();
        this.orcamentoTotal = entity.getOrcamentoTotal();
        this.descricao = entity.getDescricao();
        this.gerenteResponsavelId = entity.getGerenteResponsavel().getId();
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getPrevisaoTermino() {
        return previsaoTermino;
    }

    public BigDecimal getOrcamentoTotal() {
        return orcamentoTotal;
    }

    public String getDescricao() {
        return descricao;
    }

    public Long getGerenteResponsavelId() {
        return gerenteResponsavelId;
    }
}

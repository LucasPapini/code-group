package br.com.code.group.dto;

import br.com.code.group.entity.Projeto;
import br.com.code.group.entity.enums.ClassificacaoRisco;
import br.com.code.group.entity.enums.StatusProjeto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProjetoResponseDTO {
    private Long id;
    private String nome;
    private LocalDate dataInicio;
    private LocalDate previsaoTermino;
    private LocalDate dataRealTermino;
    private BigDecimal orcamentoTotal;
    private String descricao;
    private StatusProjeto status;
    private ClassificacaoRisco classificacaoRisco;
    private Long gerenteResponsavelId;
    private String gerenteResponsavelNome;

    public ProjetoResponseDTO() {
    }

    public ProjetoResponseDTO(Projeto entity) {
        this.id = entity.getId();
        this.nome = entity.getNome();
        this.dataInicio = entity.getDataInicio();
        this.previsaoTermino = entity.getPrevisaoTermino();
        this.dataRealTermino = entity.getDataRealTermino();
        this.orcamentoTotal = entity.getOrcamentoTotal();
        this.descricao = entity.getDescricao();
        this.status = entity.getStatus();
        // this.classificacaoRisco = entity.ge();

        if (entity.getGerenteResponsavel() != null) {
            this.gerenteResponsavelId = entity.getGerenteResponsavel().getId();
            this.gerenteResponsavelNome = entity.getGerenteResponsavel().getNome();
        }
    }

    public Long getId() {
        return id;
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

    public LocalDate getDataRealTermino() {
        return dataRealTermino;
    }

    public BigDecimal getOrcamentoTotal() {
        return orcamentoTotal;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public ClassificacaoRisco getClassificacaoRisco() {
        return classificacaoRisco;
    }

    public Long getGerenteResponsavelId() {
        return gerenteResponsavelId;
    }

    public String getGerenteResponsavelNome() {
        return gerenteResponsavelNome;
    }
}

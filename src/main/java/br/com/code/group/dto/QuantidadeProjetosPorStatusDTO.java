package br.com.code.group.dto;

import br.com.code.group.entity.enums.StatusProjeto;

public class QuantidadeProjetosPorStatusDTO {
    private StatusProjeto status;
    private Long quantidade;

    public QuantidadeProjetosPorStatusDTO() {
    }

    public QuantidadeProjetosPorStatusDTO(StatusProjeto status, Long quantidade) {
        this.status = status;
        this.quantidade = quantidade;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public Long getQuantidade() {
        return quantidade;
    }

    public void setStatus(StatusProjeto status) {
        this.status = status;
    }

    public void setQuantidade(Long quantidade) {
        this.quantidade = quantidade;
    }
}

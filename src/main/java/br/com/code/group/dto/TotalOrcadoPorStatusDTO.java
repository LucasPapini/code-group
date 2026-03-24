package br.com.code.group.dto;

import br.com.code.group.entity.enums.StatusProjeto;

import java.math.BigDecimal;

public class TotalOrcadoPorStatusDTO {
    private StatusProjeto status;
    private BigDecimal totalOrcado;

    public TotalOrcadoPorStatusDTO() {
    }

    public TotalOrcadoPorStatusDTO(StatusProjeto status, BigDecimal totalOrcado) {
        this.status = status;
        this.totalOrcado = totalOrcado;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public BigDecimal getTotalOrcado() {
        return totalOrcado;
    }

    public void setStatus(StatusProjeto status) {
        this.status = status;
    }

    public void setTotalOrcado(BigDecimal totalOrcado) {
        this.totalOrcado = totalOrcado;
    }
}

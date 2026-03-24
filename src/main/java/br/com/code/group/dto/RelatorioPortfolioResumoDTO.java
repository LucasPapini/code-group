package br.com.code.group.dto;

import java.util.List;

public class RelatorioPortfolioResumoDTO {
    private List<QuantidadeProjetosPorStatusDTO> quantidadeProjetosPorStatus;
    private List<TotalOrcadoPorStatusDTO> totalOrcadoPorStatus;
    private Double mediaDuracaoProjetosEncerrados;
    private Long totalMembrosUnicosAlocados;

    public RelatorioPortfolioResumoDTO() {
    }

    public RelatorioPortfolioResumoDTO(
            List<QuantidadeProjetosPorStatusDTO> quantidadeProjetosPorStatus,
            List<TotalOrcadoPorStatusDTO> totalOrcadoPorStatus,
            Double mediaDuracaoProjetosEncerrados,
            Long totalMembrosUnicosAlocados) {
        this.quantidadeProjetosPorStatus = quantidadeProjetosPorStatus;
        this.totalOrcadoPorStatus = totalOrcadoPorStatus;
        this.mediaDuracaoProjetosEncerrados = mediaDuracaoProjetosEncerrados;
        this.totalMembrosUnicosAlocados = totalMembrosUnicosAlocados;
    }

    public List<QuantidadeProjetosPorStatusDTO> getQuantidadeProjetosPorStatus() {
        return quantidadeProjetosPorStatus;
    }

    public void setQuantidadeProjetosPorStatus(List<QuantidadeProjetosPorStatusDTO> quantidadeProjetosPorStatus) {
        this.quantidadeProjetosPorStatus = quantidadeProjetosPorStatus;
    }

    public List<TotalOrcadoPorStatusDTO> getTotalOrcadoPorStatus() {
        return totalOrcadoPorStatus;
    }

    public void setTotalOrcadoPorStatus(List<TotalOrcadoPorStatusDTO> totalOrcadoPorStatus) {
        this.totalOrcadoPorStatus = totalOrcadoPorStatus;
    }

    public Double getMediaDuracaoProjetosEncerrados() {
        return mediaDuracaoProjetosEncerrados;
    }

    public void setMediaDuracaoProjetosEncerrados(Double mediaDuracaoProjetosEncerrados) {
        this.mediaDuracaoProjetosEncerrados = mediaDuracaoProjetosEncerrados;
    }

    public Long getTotalMembrosUnicosAlocados() {
        return totalMembrosUnicosAlocados;
    }

    public void setTotalMembrosUnicosAlocados(Long totalMembrosUnicosAlocados) {
        this.totalMembrosUnicosAlocados = totalMembrosUnicosAlocados;
    }
}

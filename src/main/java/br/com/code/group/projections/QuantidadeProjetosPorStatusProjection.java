package br.com.code.group.projections;

import br.com.code.group.entity.enums.StatusProjeto;

public interface QuantidadeProjetosPorStatusProjection {
    StatusProjeto getStatus();
    Long getQuantidade();
}

package br.com.code.group.projections;

import br.com.code.group.entity.enums.StatusProjeto;

import java.math.BigDecimal;

public interface TotalOrcadoPorStatusProjection {
    StatusProjeto getStatus();
    BigDecimal getTotalOrcado();
}

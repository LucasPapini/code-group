package br.com.code.group.dto;

import br.com.code.group.entity.enums.StatusProjeto;
import jakarta.validation.constraints.NotNull;

public class ProjetoStatusUpdateRequestDTO {
    @NotNull(message = "Status é obrigatório")
    private StatusProjeto status;

    public ProjetoStatusUpdateRequestDTO() {
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public void setStatus(StatusProjeto status) {
        this.status = status;
    }
}

package br.com.code.group.dto;

import br.com.code.group.entity.Projeto;
import br.com.code.group.entity.enums.StatusProjeto;

public class ProjetoListResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private StatusProjeto status;

    public ProjetoListResponseDTO(Long id, String nome, String descricao, StatusProjeto status) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
    }

    public ProjetoListResponseDTO(Projeto entity){
        this.id = entity.getId();
        this.nome = entity.getNome();
        this.descricao = entity.getDescricao();
        this.status = entity.getStatus();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusProjeto getStatus() {
        return status;
    }
}

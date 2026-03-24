package br.com.code.group.dto;

import br.com.code.group.entity.Membro;
import br.com.code.group.entity.enums.AtribuicaoMembro;

public class MembroResponseDTO {
    private Long id;
    private String nome;
    private AtribuicaoMembro atribuicao;

    public MembroResponseDTO() {
    }

    public MembroResponseDTO(Membro entity) {
        this.id = entity.getId();
        this.nome = entity.getNome();
        this.atribuicao = entity.getAtribuicao();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public AtribuicaoMembro getAtribuicao() {
        return atribuicao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAtribuicao(AtribuicaoMembro atribuicao) {
        this.atribuicao = atribuicao;
    }
}

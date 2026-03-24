package br.com.code.group.dto;

import br.com.code.group.entity.enums.AtribuicaoMembro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MembroCreateRequestDTO {
    @NotBlank(message = "Campo nome é obrigatório")
    @Size(min = 3, max = 80, message = "Nome deve ter entre 3 e 80 caracteres")
    private String nome;

    @NotNull(message = "Campo atribuição é obrigatório")
    private AtribuicaoMembro atribuicao;

    public MembroCreateRequestDTO() {
    }

    public MembroCreateRequestDTO(String nome, AtribuicaoMembro atribuicao) {
        this.nome = nome;
        this.atribuicao = atribuicao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public AtribuicaoMembro getAtribuicao() {
        return atribuicao;
    }

    public void setAtribuicao(AtribuicaoMembro atribuicao) {
        this.atribuicao = atribuicao;
    }
}

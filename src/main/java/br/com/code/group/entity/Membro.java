package br.com.code.group.entity;

import br.com.code.group.entity.enums.AtribuicaoMembro;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "membro")
public class Membro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private AtribuicaoMembro atribuicao;

    @OneToMany(mappedBy = "gerenteResponsavel")
    private List<Projeto> projetosGerenciados = new ArrayList<>();

    @OneToMany(mappedBy = "membro")
    private List<AlocacaoProjetoMembro> alocacoes = new ArrayList<>();

    // eFuncionario (colocar aqui ou na service?)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<Projeto> getProjetosGerenciados() {
        return projetosGerenciados;
    }

    public void setProjetosGerenciados(List<Projeto> projetosGerenciados) {
        this.projetosGerenciados = projetosGerenciados;
    }

    public List<AlocacaoProjetoMembro> getAlocacoes() {
        return alocacoes;
    }

    public void setAlocacoes(List<AlocacaoProjetoMembro> alocacoes) {
        this.alocacoes = alocacoes;
    }
}

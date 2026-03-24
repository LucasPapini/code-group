package br.com.code.group.dto;

import br.com.code.group.entity.AlocacaoProjetoMembro;
import br.com.code.group.entity.enums.AtribuicaoMembro;

import java.time.LocalDate;

public class AlocacaoResponseDTO {
    private Long id;
    private Long projetoId;
    private Long membroId;
    private String nomeDoMembro;
    private AtribuicaoMembro atribuicaoMembro;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    public AlocacaoResponseDTO() {
    }

    public AlocacaoResponseDTO(Long id, Long projetoId, Long membroId, String nomeDoMembro, AtribuicaoMembro atribuicaoMembro, LocalDate dataInicio, LocalDate dataFim) {
        this.id = id;
        this.projetoId = projetoId;
        this.membroId = membroId;
        this.nomeDoMembro = nomeDoMembro;
        this.atribuicaoMembro = atribuicaoMembro;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public AlocacaoResponseDTO(AlocacaoProjetoMembro entity){
        id = entity.getId();
        projetoId = entity.getProjeto().getId();
        membroId = entity.getMembro().getId();
        nomeDoMembro = entity.getMembro().getNome();
        atribuicaoMembro = entity.getMembro().getAtribuicao();
        dataInicio = entity.getDataInicio();
        dataFim = entity.getDataFim();
    }

    public Long getId() {
        return id;
    }

    public Long getProjetoId() {
        return projetoId;
    }

    public Long getMembroId() {
        return membroId;
    }

    public String getNomeDoMembro() {
        return nomeDoMembro;
    }

    public AtribuicaoMembro getAtribuicaoMembro() {
        return atribuicaoMembro;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }
}

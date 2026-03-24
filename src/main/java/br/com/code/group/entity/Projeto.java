package br.com.code.group.entity;

import br.com.code.group.entity.enums.ClassificacaoRisco;
import br.com.code.group.entity.enums.StatusProjeto;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projeto")
public class Projeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private LocalDate dataInicio;

    private LocalDate previsaoTermino;

    private LocalDate dataRealTermino;

    @Column(precision = 15, scale = 2)
    private BigDecimal orcamentoTotal;

    @Column(length = 1000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusProjeto status;

    @Enumerated(EnumType.STRING)
    private ClassificacaoRisco classificacaoRisco;

    @ManyToOne
    @JoinColumn(name = "gerente_responsavel_id", nullable = false)
    private Membro gerenteResponsavel;

    @OneToMany(mappedBy = "projeto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AlocacaoProjetoMembro> alocacoes = new ArrayList<>();

    // getClassificacaoRisco
    @Transient
    public ClassificacaoRisco getClassificacaoRisco(){
        if(orcamentoTotal == null || dataInicio == null || previsaoTermino == null){
            return null;
        }
        // Faixa de data referencia pra não esquecer https://www.youtube.com/watch?v=17_tFE6Xna8
        long meses = ChronoUnit.MONTHS.between(dataInicio, previsaoTermino);
        if(meses == 0 && dataInicio.isBefore(previsaoTermino)) meses = 1;

        // Alto risco
        if (orcamentoTotal.compareTo(new BigDecimal("500000")) > 0 || meses > 6) {
            return ClassificacaoRisco.ALTO;
        }

        // Baixo risco
        if (orcamentoTotal.compareTo(new BigDecimal("100000")) <= 0 && meses <= 3) {
            return ClassificacaoRisco.BAIXO;
        }

        // Medio
        return ClassificacaoRisco.MEDIO;
    }

    // podeSerExcluido
    public boolean podeserExcluido(){
        return  status != StatusProjeto.INICIADO &&
                status != StatusProjeto.EM_ANDAMENTO &&
                status != StatusProjeto.ENCERRADO;
    }

    // contarMembrosAlocados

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

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getPrevisaoTermino() {
        return previsaoTermino;
    }

    public void setPrevisaoTermino(LocalDate previsaoTermino) {
        this.previsaoTermino = previsaoTermino;
    }

    public LocalDate getDataRealTermino() {
        return dataRealTermino;
    }

    public void setDataRealTermino(LocalDate dataRealTermino) {
        this.dataRealTermino = dataRealTermino;
    }

    public BigDecimal getOrcamentoTotal() {
        return orcamentoTotal;
    }

    public void setOrcamentoTotal(BigDecimal orcamentoTotal) {
        this.orcamentoTotal = orcamentoTotal;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public void setStatus(StatusProjeto status) {
        this.status = status;
    }

    public Membro getGerenteResponsavel() {
        return gerenteResponsavel;
    }

    public void setGerenteResponsavel(Membro gerenteResponsavel) {
        this.gerenteResponsavel = gerenteResponsavel;
    }

    public List<AlocacaoProjetoMembro> getAlocacoes() {
        return alocacoes;
    }

    public void setAlocacoes(List<AlocacaoProjetoMembro> alocacoes) {
        this.alocacoes = alocacoes;
    }

    public void setClassificacaoRisco(ClassificacaoRisco classificacaoRisco) {
        this.classificacaoRisco = classificacaoRisco;
    }

    @Override
    public String toString() {
        return "Projeto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dataInicio=" + dataInicio +
                ", previsaoTermino=" + previsaoTermino +
                ", dataRealTermino=" + dataRealTermino +
                ", orcamentoTotal=" + orcamentoTotal +
                ", descricao='" + descricao + '\'' +
                ", status=" + status +
                ", gerenteResponsavel=" + gerenteResponsavel +
                ", alocacoes=" + alocacoes +
                '}';
    }
}

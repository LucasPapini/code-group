package br.com.code.group.repository;

import br.com.code.group.entity.AlocacaoProjetoMembro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AlocacaoProjetoMembroRepository extends JpaRepository<AlocacaoProjetoMembro, Long> {
    @Query("""
        SELECT COUNT(DISTINCT a.membro.id)
        FROM AlocacaoProjetoMembro a
    """)
    Long contarMembrosUnicosAlocados();
}

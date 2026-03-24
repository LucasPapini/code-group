package br.com.code.group.repository;

import br.com.code.group.dto.QuantidadeProjetosPorStatusDTO;
import br.com.code.group.dto.TotalOrcadoPorStatusDTO;
import br.com.code.group.entity.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {

}

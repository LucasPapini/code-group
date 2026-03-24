package br.com.code.group.service;

import br.com.code.group.controller.ProjetoController;
import br.com.code.group.dto.QuantidadeProjetosPorStatusDTO;
import br.com.code.group.dto.RelatorioPortfolioResumoDTO;
import br.com.code.group.dto.TotalOrcadoPorStatusDTO;
import br.com.code.group.repository.AlocacaoProjetoMembroRepository;
import br.com.code.group.repository.ProjetoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RelatorioPortfolioService {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private ProjetoRepository projetoRepository;

    @Autowired
    private AlocacaoProjetoMembroRepository alocacaoRepository;

    @Transactional(readOnly = true)
    public RelatorioPortfolioResumoDTO gerarResumo() {
        logger.info("[SERVICE][METHOD::gerarResumo] || Gerando relatório resumido do portfólio...");

        return null;
    }
}

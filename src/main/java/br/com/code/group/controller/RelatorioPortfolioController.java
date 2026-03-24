package br.com.code.group.controller;

import br.com.code.group.controller.docs.RelatorioPortfolioControllerDocs;
import br.com.code.group.dto.RelatorioPortfolioResumoDTO;
import br.com.code.group.service.RelatorioPortfolioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relatorios/portfolio")
public class RelatorioPortfolioController implements RelatorioPortfolioControllerDocs {
    private static final Logger logger = LoggerFactory.getLogger(ProjetoController.class.getName());

    @Autowired
    private RelatorioPortfolioService service;

    @GetMapping("/resumo")
    public ResponseEntity<RelatorioPortfolioResumoDTO> gerarResumo() {
        logger.info("[CONTROLLER][METHOD::gerarResumo] || Gerando relatório resumido do portfólio...");
        RelatorioPortfolioResumoDTO response = service.gerarResumo();
        return ResponseEntity.ok(response);
    }
}

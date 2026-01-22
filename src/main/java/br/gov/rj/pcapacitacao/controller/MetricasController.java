package br.gov.rj.pcapacitacao.controller;

import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasAdminRespDto;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasAlunoRespDto;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasInstrutorRespDto;
import br.gov.rj.pcapacitacao.service.MetricasService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/metricas")
@Data
public class MetricasController {

    @Autowired
    private MetricasService service;

    @GetMapping("/metricas-aluno/{idContaAluno}")
    public ResponseEntity<MetricasAlunoRespDto> obterMetricasAluno(
            @PathVariable("idContaAluno") Long idContaAluno) throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obterMetricasAluno(idContaAluno));
    }

    @GetMapping("/metricas-instrutor")
    public ResponseEntity<MetricasInstrutorRespDto> obterMetricasInstrutor() throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obterMetricasInstrutor());
    }

    @GetMapping("/metricas-admin")
    public ResponseEntity<MetricasAdminRespDto> obterMetricasAdmin() throws RecursoNaoEncontradoException {
        return ResponseEntity.ok(service.obterMetricasAdmin());
    }


}

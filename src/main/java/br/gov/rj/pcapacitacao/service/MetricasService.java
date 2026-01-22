package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasAdminRespDto;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasAlunoRespDto;
import br.gov.rj.pcapacitacao.model.dto.metricas.MetricasInstrutorRespDto;
import br.gov.rj.pcapacitacao.model.mapper.AulaConteudoMapper;
import br.gov.rj.pcapacitacao.model.mapper.AulaMapper;
import br.gov.rj.pcapacitacao.repository.AulaConteudoRepository;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Data
public class MetricasService {

    private final AulaConteudoRepository aulaConteudoRepository;
    private AulaMapper mapper;
    private AulaConteudoMapper aulaConteudoMapper;
    private AulaRepository repository;
    private ArquivoService arquivoService;
    private ModuloRepository moduloRepository;

    private static final Logger logger = LoggerFactory.getLogger(MetricasService.class);

    public MetricasAlunoRespDto obterMetricasAluno(Long idContaAluno) {
        return new MetricasAlunoRespDto(1, 2, 3, 4);
    }

    public MetricasInstrutorRespDto obterMetricasInstrutor() {
        return new MetricasInstrutorRespDto(0, 0, 0, 0);
    }

    public MetricasAdminRespDto obterMetricasAdmin() {
        return new MetricasAdminRespDto(0, 0, 0, 0);
    }
}

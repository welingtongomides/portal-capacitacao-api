package br.gov.rj.pcapacitacao.service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
import br.gov.rj.pcapacitacao.model.dto.CursoTipologiaRespDto;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Data
public class CursoService {
    private CursoRepository cursoRepository;
    private CursoMapper mapper;

    public List<CursoTipologiaRespDto> obterCursoPorTipologia(Long id) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("id", id);
        return mapper.toCursoTipologiaList(cursoRepository.findNative("curso-tipologia-list", parameters));

    }
}

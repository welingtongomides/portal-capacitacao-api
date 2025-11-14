package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.model.dto.CursoRespDto;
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

    public List<CursoRespDto> obterCursoPorTipologia(Long id) {
        return mapper.toDto(cursoRepository.findByIdTipologia(id));
    }
}

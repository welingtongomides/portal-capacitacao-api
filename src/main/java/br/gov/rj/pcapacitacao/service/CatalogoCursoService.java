package br.gov.rj.pcapacitacao.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.model.dto.catalogocurso.ContadoresDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class CatalogoCursoService {
	
	private CursoRepository cursoRepository;
	private InscricaoCursoRepository inscricaoCursoRepository;
	private TrilhaAprendizagemRepository trilhaAprendizagemRepository;
	
	public ContadoresDto obterContadores() {
		
		ContadoresDto contadores = new ContadoresDto();
		contadores.setCursosAbertos(cursoRepository.countByStatusCurso(StatusCursoEnum.ABERTO));
		contadores.setInscricoes(inscricaoCursoRepository.totalInscricoes());
		contadores.setServidoresCapacitados(inscricaoCursoRepository.countByStatusAndamento(StatusAndamentoCursoEnum.CONCLUIDO));
		
		
		return contadores;
        
    }
	
	public List<Integer> listaCargaHoraria(){
		return cursoRepository.listaCargaHoraria();
	}
	
	public List<TrilhaAprendizagemDto> listaTrilhaAprendizagem() {
		return trilhaAprendizagemRepository.listarTrilhaAprendizagem();
	}

}

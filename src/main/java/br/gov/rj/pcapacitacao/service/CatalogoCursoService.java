package br.gov.rj.pcapacitacao.service;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.catalogocurso.ContadoresDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoDto;
import br.gov.rj.pcapacitacao.model.dto.curso.CursoCatalogoFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem.TrilhaAprendizagemDto;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.CursoMapper;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.TrilhaAprendizagemRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class CatalogoCursoService {
	
	private CursoRepository cursoRepository;
	private InscricaoCursoRepository inscricaoCursoRepository;
	private TrilhaAprendizagemRepository trilhaAprendizagemRepository;
	private CursoMapper cursoMapper;
	
	public ContadoresDto obterContadores() {
		
		ContadoresDto contadores = new ContadoresDto();
		contadores.setCursosAbertos(cursoRepository.countByStatusCurso(StatusCursoEnum.ABERTO));
		contadores.setInscricoes(inscricaoCursoRepository.totalInscricoes());
		contadores.setServidoresCapacitados(inscricaoCursoRepository.countByStatusAndamento(StatusAndamentoCursoEnum.CONCLUIDO));
		
		
		return contadores;
        
    }
	
	@Cacheable(cacheNames = "lista-carga-horaria")
	public List<Integer> listaCargaHoraria(){
		return cursoRepository.listaCargaHoraria();
	}
	
	@Cacheable(cacheNames = "lista-trilhas-publicadas")
	public List<TrilhaAprendizagemDto> listaTrilhasPublicadas() {
		return trilhaAprendizagemRepository.listarTrilhaAprendizagem(Boolean.TRUE);
	}
	
	
	@Cacheable(cacheNames = "cursos", key = "#filtro")
	public PageableRespDto<CursoCatalogoDto> pesquisar(CursoCatalogoFiltroDto filtro) {

        DynamicParameters parameters = DynamicParameters.get();
        
        parameters.appendSimNao("publicado", true);
        
        if(StringUtils.isNoneBlank(filtro.getTextoLivre())) {
        	parameters.appendLike("textoLivre", filtro.getTextoLivre().toUpperCase());
        	parameters.append("textoLivreContains", filtro.getTextoLivre());
        }
        
        parameters.append("modalidade", filtro.getModalidade());
        parameters.append("tipologia", filtro.getTipologia());
        parameters.append("trilha", filtro.getTrilha());
        parameters.append("tipoInscricao", filtro.getTipoInscricao());
        parameters.append("cargaHoraria", filtro.getCargaHoraria());
        if(filtro.getIdConta() != null && filtro.getIdConta() > 0) {
        	parameters.append("idConta", filtro.getIdConta());
        }
        else {
        	parameters.append("idConta", 0);
        }
        	

        Integer count = cursoMapper.toInteger(cursoRepository.findOneNative("cursos-pesquisa-paginado-count", parameters));

        PageableRespDto<CursoCatalogoDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<CursoCatalogoDto> itens = cursoMapper.toMapNativeCursoCatalogo(cursoRepository.findNative("cursos-pesquisa-paginado", parameters));

        pageMap.setContent(itens);

        return pageMap;
    }


}

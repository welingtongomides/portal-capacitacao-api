package br.gov.rj.pcapacitacao.service;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.BlocoQuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.BlocoQuemSomosEntity;
import br.gov.rj.pcapacitacao.model.entity.QuemSomosEntity;
import br.gov.rj.pcapacitacao.model.mapper.QuemSomosMapper;
import br.gov.rj.pcapacitacao.repository.QuemSomosRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class QuemSomosService {

	@Autowired
	private QuemSomosRepository repository;

	@Autowired
	private QuemSomosMapper mapper;

	public PageableRespDto<QuemSomosDto> pesquisar(Integer pageNumber, Integer pageSize, String titulo, String descricao, Boolean publicado) {

		DynamicParameters parameters = DynamicParameters.get();
		parameters.appendLike("titulo", titulo != null ? titulo.toUpperCase() : null);
		parameters.appendLike("descricao", descricao != null ? descricao.toUpperCase() : null);
		parameters.appendSimNao("publicado", publicado);

		Integer count = mapper
				.toInteger(repository.findOneNative("quemsomos-paginado-count", parameters));

		PageableRespDto<QuemSomosDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, pageNumber, pageSize);

		List<QuemSomosDto> itens = mapper
				.toMapNativeQuemSomos(repository.findNative("quemsomos-paginado", parameters));

		pageMap.setContent(itens);
		return pageMap;

	}
	
	@Transactional
	public void salvar(QuemSomosReqDto dto, Map<String, MultipartFile> arquivosMultipart) 
													throws IOException, ApplicationException {
		// Converte DTO principal para entidade
	    QuemSomosEntity entity = mapper.toEntitySemBlocos(dto); // sem os blocos inicialmente

	    // Mapeia e adiciona os blocos com arquivos
	    List<BlocoQuemSomosEntity> blocos = IntStream.range(0, dto.getBlocos().size())
	        .mapToObj(i -> {
	            BlocoQuemSomosReqDto blocoDto = dto.getBlocos().get(i);
	            BlocoQuemSomosEntity bloco = mapper.toEntity(blocoDto);
	            bloco.setQuemSomos(entity); // vincula o quemSomos pai
	            
	            // Mapeia arquivos para o bloco
	            List<ArquivoEntity> arquivos = IntStream.range(0, blocoDto.getArquivos().size())
	                .mapToObj(j -> {
	                    ArquivoReqDto arqDto = blocoDto.getArquivos().get(j);
	                    ArquivoEntity arquivo = mapper.toEntity(arqDto);

	                    String key = String.format("blocos[%d].arquivos[%d].file", i, j);
	                    MultipartFile file = arquivosMultipart.get(key);

	                    if (file != null && !file.isEmpty()) {
	                        try {
	                            arquivo.setArquivo(file.getBytes());
	                            arquivo.setDataCadastro(LocalDateTime.now());
	                        } catch (IOException e) {
	                            throw new UncheckedIOException("Erro ao ler o arquivo: " + file.getOriginalFilename(), e);
	                        }
	                    }

	                    return arquivo;
	                })
	                .collect(Collectors.toList());

	            bloco.setArquivos(arquivos);
	            return bloco;
	        })
	        .collect(Collectors.toList());

	    entity.setBlocos(blocos);

	    // Salva a entidade principal com os blocos e arquivos (via tabela intermediária)
	    repository.save(entity);
	}

}

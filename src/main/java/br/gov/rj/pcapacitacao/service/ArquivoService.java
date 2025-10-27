package br.gov.rj.pcapacitacao.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.ArquivoDownloadDto;
import br.gov.rj.pcapacitacao.model.dto.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.model.mapper.ArquivoMapper;
import br.gov.rj.pcapacitacao.repository.ArquivoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ArquivoService {

	@Autowired
	private ArquivoRepository repository;

	@Autowired
	private ArquivoMapper mapper;

	public List<ArquivoRespDto> listarArquivosQuemSomosBloco(Long idBlocoQuemSomos) {
		DynamicParameters parameters = DynamicParameters.get();
		parameters.append("idBlocoQuemSomos", idBlocoQuemSomos);
		return mapper.toMapNativeArquivo(repository.findNative("arquivo-quemsomos-bloco-list", parameters));
	}

	@Transactional(propagation = Propagation.REQUIRED, readOnly = false)
	public void remover(Long id) throws ApplicationException {
		if (!repository.existsById(id)) {
			throw new RecursoNaoEncontradoException();
		}
		
		repository.deleteReferenciaDocumento(id);

		repository.deleteById(id);
	}

	public ArquivoDownloadDto obterArquivo(Long idArquivo) throws ApplicationException {
		ArquivoEntity entity = repository.findById(idArquivo).orElseThrow(() -> new RecursoNaoEncontradoException());
		return new ArquivoDownloadDto(entity.getNome(), entity.getArquivo());
	}

	@Transactional(propagation = Propagation.REQUIRED, readOnly = false)
	public ArquivoRespDto alterar(ArquivoReqDto body) throws ApplicationException {
		ArquivoEntity entity = repository.findById(body.getId()).orElseThrow(() -> new RecursoNaoEncontradoException());
		entity.setDescricao(body.getDescricao());
		repository.save(entity);
		return mapper.toDto(entity);
	}

	@Transactional(propagation = Propagation.REQUIRED, readOnly = false)
	public ArquivoEntity incluir(String descricao, TipoArquivoEnum tipoArquivo, MultipartFile file, String url) {

		ArquivoEntity arquivoEntity = new ArquivoEntity();
		try {
			arquivoEntity.setArquivo(file.getBytes());
		} catch (IOException e) {
			//
		}
		arquivoEntity.setDataCadastro(LocalDateTime.now());
		arquivoEntity.setNome(file.getOriginalFilename());
		arquivoEntity.setDescricao(descricao);
		arquivoEntity.setTipo(tipoArquivo);
		arquivoEntity.setUrl(url);
		repository.save(arquivoEntity);
		return arquivoEntity;
	}

	@Transactional(propagation = Propagation.REQUIRED, readOnly = false)
	public ArquivoEntity alterar(Long idArquivo, MultipartFile file) {

		Optional<ArquivoEntity> arq = repository.findById(idArquivo);

		if (arq.isPresent()) {
			ArquivoEntity arquivoEntity = arq.get();
			try {
				arquivoEntity.setArquivo(file.getBytes());
			} catch (IOException e) {
			}
			arquivoEntity.setNome(file.getOriginalFilename());
			repository.save(arquivoEntity);
			return arquivoEntity;
		}
		return null;

	}



}

package br.gov.rj.pcapacitacao.service;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaReqDto;
import br.gov.rj.pcapacitacao.model.dto.conta.ContaRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.mapper.ContaMapper;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ContaService {

	private ContaRepository contaRepository;

	private ContaMapper contaMapper;

	public ContaRespDto incluir(ContaReqDto requestDto) {

		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		return contaMapper.toDto(entity);

	}

	public ContaRespDto alterar(ContaReqDto requestDto) {

		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		return contaMapper.toDto(entity);

	}
	
	public ContaRespDto obter(Long id) throws ApplicationException {
		ContaEntity entity = contaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		return contaMapper.toDto(entity);

	}
	

}

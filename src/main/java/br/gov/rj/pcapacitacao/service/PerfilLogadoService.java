package br.gov.rj.pcapacitacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.dto.conta.PerfilLogadoReqDto;
import br.gov.rj.pcapacitacao.model.entity.PerfilLogadoEntity;
import br.gov.rj.pcapacitacao.repository.PerfilLogadoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PerfilLogadoService {

	private final PerfilLogadoRepository perfilLogadoRepository;

	@Transactional(rollbackFor = Exception.class)
	public void incluir(PerfilLogadoReqDto requestDto) throws ApplicationException {
		PerfilLogadoEntity entity = new PerfilLogadoEntity();
		entity.setIdConta(requestDto.getIdConta());
		entity.setIdPefil(requestDto.getIdPerfil());
		
		perfilLogadoRepository.save(entity);

	}

	
	
}

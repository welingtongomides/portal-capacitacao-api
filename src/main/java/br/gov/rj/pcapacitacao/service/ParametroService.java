package br.gov.rj.pcapacitacao.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroReqDto;
import br.gov.rj.pcapacitacao.model.dto.parametros.ParametroRespDto;
import br.gov.rj.pcapacitacao.model.entity.ParametroEntity;
import br.gov.rj.pcapacitacao.model.mapper.ParametroMapper;
import br.gov.rj.pcapacitacao.repository.ParametroRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ParametroService {
	
	@Autowired
	private ParametroRepository parametroRepository;
	
	private ParametroMapper parametroMapper;
	
	@Cacheable(cacheNames = "parametros")
	public List<ParametroRespDto> listar() {
		return parametroMapper.toDtoList(parametroRepository.findAll());
	}
	
	@Cacheable(cacheNames = "parametros", key = "#sigla")
	public ParametroRespDto obter(String sigla) throws NegocioException {
		ParametroEntity parametro = parametroRepository.findById(sigla)
				.orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
		
		return parametroMapper.toDto(parametro);
	}
	
	@Transactional
	@CacheEvict(cacheNames = "parametros", allEntries = true)
	public List<ParametroRespDto> salvar(List<ParametroReqDto> dtos) throws ApplicationException{
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		
		String usuario = null;
		if (auth instanceof JwtAuthenticationToken jwtAuth) {
		    Jwt token = jwtAuth.getToken();
		    usuario = token.getClaimAsString("preferred_username");
		}
		
		for(ParametroReqDto dto: dtos) {
			Optional<ParametroEntity> entidade = parametroRepository.findById(dto.getSigla());
			if(entidade.isEmpty()) {
				throw new NegocioException(MessageKeyEnum.MSG060, dto.getSigla());
			}
			else {
				ParametroEntity parametro = entidade.get();
				parametro.setValor(dto.getValor());
				parametro.setUsuario(usuario);
	
				parametroRepository.save(parametro);
			}
		}
		
		return parametroMapper.toDtoList(parametroRepository.findAll());
		
	}

}

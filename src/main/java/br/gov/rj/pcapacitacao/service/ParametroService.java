package br.gov.rj.pcapacitacao.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.dto.ParametroDto;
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
	
	public List<ParametroDto> listar() {
		return parametroMapper.toDtoList(parametroRepository.findAll());
	}
	
	public ParametroDto obter(String sigla) throws NegocioException {
		ParametroEntity parametro = parametroRepository.findById(sigla)
				.orElseThrow(() -> new NegocioException(MessageKeyEnum.ENTITY_NOTFOUND));
		
		return parametroMapper.toDto(parametro);
	}
	
	@Transactional
	public List<ParametroDto> salvar(List<ParametroDto> dtos){
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		String usuarioTemp = null;

		if (auth instanceof JwtAuthenticationToken jwtAuth) {
		    Jwt token = jwtAuth.getToken();
		    usuarioTemp = token.getClaimAsString("preferred_username");
		}

		final String usuario = usuarioTemp;

		dtos.forEach(dto -> dto.setUsuario(usuario));
		
		List<ParametroEntity> entities = parametroRepository.saveAll(parametroMapper.toEntityList(dtos));
		
		return parametroMapper.toDtoList(entities);
		
	}

}

package br.gov.rj.pcapacitacao.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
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

	public ContaRespDto incluir(ContaReqDto requestDto) throws ApplicationException{

		if (contaRepository.cpfJaCadastradado(requestDto.getNumeroCpf())) {
			throw new NegocioException(MessageKeyEnum.MSG050);
		}

		verificaVinculoComoServidor(requestDto.getNumeroCpf()); 
		validarSenha(requestDto.getSenha());
		
		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		return contaMapper.toDto(entity);

	}

	public ContaRespDto alterar(ContaReqDto requestDto) throws ApplicationException{

		ContaEntity entity = contaMapper.toEntity(requestDto);

		contaRepository.save(entity);
		return contaMapper.toDto(entity);

	}
	
	public ContaRespDto obterConta(Long id) throws ApplicationException {
		ContaEntity entity = contaRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException());
		return contaMapper.toDto(entity);

	}
	
	private void validarSenha(String senha) throws ApplicationException {
        if (senha == null) {
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }

        String regex = "^(?=.*[A-Z])(?=.*[!@#$%^&*-])(?=.*[0-9]).{1,10}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(senha);

        if(!matcher.matches()){
        	throw new NegocioException(MessageKeyEnum.MSG051);
        }
    }
	
    //TODO: falta verificar como fazer a consulta se o usuário eh um servidor publico.
	private void verificaVinculoComoServidor(String numeroCPF) {
    	
    }
	
}

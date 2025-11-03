package br.gov.rj.pcapacitacao.service;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.repository.ContaRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ContaService {

	private ContaRepository contaRepository;
	
	
}

package br.gov.rj.pcapacitacao.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import br.gov.rj.pcapacitacao.model.dto.perfil.PerfilDto;
import br.gov.rj.pcapacitacao.model.mapper.ContaMapper;
import br.gov.rj.pcapacitacao.repository.ContaPerfilRepository;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class PerfilService {
	final PerfilKeycloakService perfilKeycloakService;

	public List<PerfilDto> listarPerfis() {
		return perfilKeycloakService.listarPerfis();
	}

	public List<PerfilDto> listarPerfis(String nome) {
		List<PerfilDto> perfis = listarPerfis();
		List<PerfilDto> perfisFiltrado = new ArrayList<PerfilDto>();
		if (perfis != null) {
			perfis.forEach(perfil -> {
				if (perfil.getNome().toUpperCase().contains(nome.toUpperCase())) {
					perfisFiltrado.add(perfil);
				}
			});
		}

		return perfisFiltrado;
	}

}

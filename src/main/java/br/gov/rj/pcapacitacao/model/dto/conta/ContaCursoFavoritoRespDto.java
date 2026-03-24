package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaCursoFavoritoRespDto implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private ContaRespDto conta;
	
	private CursoRespDto curso;

}

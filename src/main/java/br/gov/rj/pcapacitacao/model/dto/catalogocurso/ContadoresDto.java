package br.gov.rj.pcapacitacao.model.dto.catalogocurso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ContadoresDto {

	private long cursosAbertos;
	private long inscricoes;
	private long servidoresCapacitados;

}

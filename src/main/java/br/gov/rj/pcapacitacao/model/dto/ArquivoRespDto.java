package br.gov.rj.pcapacitacao.model.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArquivoRespDto {

	private Long id;

	private String nome;

	private String descricao;

	private LocalDateTime dataCadastro;
	
	private String url;
	
}

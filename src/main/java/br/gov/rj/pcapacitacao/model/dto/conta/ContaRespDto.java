package br.gov.rj.pcapacitacao.model.dto.conta;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaRespDto {

	private Long id;
	
	private String numeroCpf;

	private String nomeUsuario;

	private String emailUsuario;

	private String numeroTelefone;

	private String ufOrgao;

	private String cidade;

	private String pais;

	private String orgao;

	private LocalDate dataNascimento;

	private Integer tipoVinculo;

	private Integer tipoEscolaridade;

	private Integer tipoGenero;

	private Integer tipoEsfera;

	private Integer tipoPoder;

	private Boolean temFuncaoComissionada;

	private String funcaoComissionada;

}

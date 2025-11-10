package br.gov.rj.pcapacitacao.model.dto.conta;

import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.TipoEscolaridadeEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEsferaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoGeneroEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoPoderEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoVinculoEnum;
import br.gov.rj.pcapacitacao.model.enums.UnidadeFederativaEnum;
import br.gov.rj.pcapacitacao.service.utils.validation.CPF;
import br.gov.rj.pcapacitacao.service.utils.validation.OnlyNumbers;
import br.gov.rj.pcapacitacao.service.utils.validation.UF;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaReqDto {

	private Long id;
	
	@CPF
	private String numeroCpf;

	@NotBlank
	private String nomeUsuario;

	@NotBlank
	@Email
	private String emailUsuario;

	@NotBlank
	@OnlyNumbers
	private String numeroTelefone;

	@NotBlank
	private String cidade;

	@NotBlank
	private String pais;

	@NotBlank
	private String orgao;
	
	@NotBlank
	private String perfil;

	@NotNull
	private LocalDate dataNascimento;

	@NotNull
	private UnidadeFederativaEnum ufOrgao;

	@NotNull
	private TipoVinculoEnum tipoVinculo;

	@NotNull
	private TipoEscolaridadeEnum tipoEscolaridade;

	@NotNull
	private TipoGeneroEnum tipoGenero;

	@NotNull
	private TipoEsferaEnum tipoEsfera;

	@NotNull
	private TipoPoderEnum tipoPoder;

	@NotNull
	private Boolean temFuncaoComissionada;

	private String funcaoComissionada;
	
	private String senha;

}

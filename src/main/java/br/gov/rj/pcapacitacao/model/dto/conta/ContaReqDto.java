package br.gov.rj.pcapacitacao.model.dto.conta;

import java.time.LocalDate;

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

	@NotBlank(message = "Nome do usuário é obrigatório.")
	private String nomeUsuario;

	@NotBlank(message = "Email do usuário é obrigatório.")
	@Email(message = "Email inválido.")
	private String emailUsuario;

	@NotBlank(message = "Numero do telefone usuário é obrigatório.")
	@OnlyNumbers
	private String numeroTelefone;

	@NotBlank(message = "Sigla da UF do usuario é obrigatório.")
	@UF
	private String ufOrgao;

	@NotBlank(message = "Nome da cidade é obrigatório.")
	private String cidade;

	@NotBlank(message = "Nome do pais é obrigatório.")
	private String pais;

	@NotBlank(message = "Nome do orgão do usuário é obrigatório.")
	private String orgao;

	@NotNull(message = "Data de nascimento do usuario é obrigatório.")
	private LocalDate dataNascimento;

	@NotNull(message = "Tipo de vínculo do usuario é obrigatório.")
	private Integer tipoVinculo;

	@NotNull(message = "Escolaridade do usuario é obrigatório.")
	private Integer tipoEscolaridade;

	@NotNull(message = "Gênero do usuario é obrigatório.")
	private Integer tipoGenero;

	@NotNull(message = "Esfera é obrigatório.")
	private Integer tipoEsfera;

	@NotNull(message = "Tipo de poder é obrigatório.")
	private Integer tipoPoder;

	private Boolean temFuncaoComissionada;

	private String funcaoComissionada;
	
	private String senha;

}

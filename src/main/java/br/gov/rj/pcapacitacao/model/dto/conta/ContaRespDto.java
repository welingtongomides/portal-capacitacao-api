package br.gov.rj.pcapacitacao.model.dto.conta;

import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.TipoEscolaridadeEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEsferaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoGeneroEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoPoderEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoVinculoEnum;
import br.gov.rj.pcapacitacao.model.enums.UnidadeFederativaEnum;
import jakarta.validation.constraints.NotNull;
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

	private String cidade;

	private String pais;

	private String orgao;
	
	private String perfil;

	private LocalDate dataNascimento;

	private UnidadeFederativaEnum ufOrgao;

	private TipoVinculoEnum tipoVinculo;

	private TipoEscolaridadeEnum tipoEscolaridade;

	private TipoGeneroEnum tipoGenero;

	private TipoEsferaEnum tipoEsfera;

	private TipoPoderEnum tipoPoder;

	private Boolean temFuncaoComissionada;

	private String funcaoComissionada;

}

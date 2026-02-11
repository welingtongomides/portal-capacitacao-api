package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import br.gov.rj.pcapacitacao.model.enums.PaisEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEscolaridadeEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEsferaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoGeneroEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoPoderEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoVinculoEnum;
import br.gov.rj.pcapacitacao.model.enums.UnidadeFederativaEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaRespDto implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private String idKeyCloak;
	
	private String cpf;

	private String nomeUsuario;

	private String emailUsuario;

	private String telefone;

	private String cidade;

	private String pais;
	
	private PaisEnum codigoPais;

	private String orgao;
	
	private String perfil;

	private LocalDate dataNascimento;

	private UnidadeFederativaEnum ufOrgao;

	private TipoVinculoEnum vinculo;

	private TipoEscolaridadeEnum escolaridade;

	private TipoGeneroEnum genero;

	private TipoEsferaEnum esfera;

	private TipoPoderEnum poder;

	private Boolean temFuncaoComissionada;
	
	private Boolean habilitado;

	private String funcaoComissionada;

    private List<ContaPerfilRespDto> perfis;
	
}

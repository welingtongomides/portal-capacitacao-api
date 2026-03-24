package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.envers.Audited;

import br.gov.rj.pcapacitacao.model.converter.PaisEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoEscolaridadeEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoEsferaEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoGeneroEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoPoderEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoVinculoEnumConverter;
import br.gov.rj.pcapacitacao.model.converter.UnidadeFederativaEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.PaisEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEscolaridadeEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEsferaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoGeneroEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoPoderEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoVinculoEnum;
import br.gov.rj.pcapacitacao.model.enums.UnidadeFederativaEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_CONTA", schema = "PORTAL_CAPACITACAO")
@Audited
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ContaEntity {

	@Id
	@SequenceGenerator(name = "CONTA_SEQ_GENERATOR", sequenceName = "SQ_TBCONTA", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CONTA_SEQ_GENERATOR")
	@Column(name = "ID_CONTA", nullable = false)
	private Long id;
	
	@Column(name = "ID_KEYCLOAK")
	private String idKeyCloak;

	@Column(name = "NR_CPF")
	private String cpf;

	@Column(name = "NM_USUARIO")
	private String nomeUsuario;

	@Column(name = "EM_USUARIO")
	private String emailUsuario;

	@Column(name = "NR_TELEFONE")
	private String telefone;

	@Column(name = "DS_CIDADE")
	private String cidade;

	@Column(name = "CD_PAIS")
	@Convert(converter = PaisEnumConverter.class)
	private PaisEnum pais;

	@Column(name = "DS_ORGAO")
	private String orgao;

	@Column(name = "DT_NASCIMENTO")
	private LocalDate dataNascimento;

	@Column(name = "DT_CADASTRO", updatable = false)
	private LocalDate dataCadastro;
	
	@Column(name = "SG_UF_ORGAO")
	@Convert(converter = UnidadeFederativaEnumConverter.class)
	private UnidadeFederativaEnum ufOrgao;

	@Column(name = "TP_VINCULO")
	@Convert(converter = TipoVinculoEnumConverter.class)
	private TipoVinculoEnum vinculo;

	@Column(name = "TP_ESCOLARIDADE")
	@Convert(converter = TipoEscolaridadeEnumConverter.class)
	private TipoEscolaridadeEnum escolaridade;

	@Column(name = "TP_GENERO")
	@Convert(converter = TipoGeneroEnumConverter.class)
	private TipoGeneroEnum genero;

	@Column(name = "TP_ESFERA")
	@Convert(converter = TipoEsferaEnumConverter.class)
	private TipoEsferaEnum esfera;

	@Column(name = "TP_PODER")
	@Convert(converter = TipoPoderEnumConverter.class)
	private TipoPoderEnum poder;

	@Column(name = "FL_FUNCAO_COMISSIONADA")
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean temFuncaoComissionada;

	@Column(name = "DS_FUNCAO_COMISSIONADA")
	private String funcaoComissionada;
	
	@Column(name = "FL_HABILITADO")
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean habilitado;
	
    @OneToMany(mappedBy = "conta", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<ContaPerfilEntity> perfis;
    
    @PrePersist
    public void preInsert() {
    	setDataCadastro(LocalDate.now());
    }
}

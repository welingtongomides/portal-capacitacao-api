package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
	
	@Column(name = "NR_CPF")
	private String numeroCpf;
	
	@Column(name = "NM_USUARIO")
	private String nomeUsuario;
	
	@Column(name = "EM_USUARIO")
	private String emailUsuario;
	
	@Column(name = "NR_TELEFONE")
	private String numeroTelefone;
	
	@Column(name = "SG_UF_ORGAO")
	private String ufOrgao;
	
	@Column(name = "DS_CIDADE")
	private String cidade;
	
	@Column(name = "DS_PAIS")
	private String pais;
	
	@Column(name = "DS_ORGAO")
	private String orgao;
	
	@Column(name = "DT_NASCIMENTO")
	private LocalDate dataNascimento;
	
	@Column(name = "TP_ESCOLARIDADE")
	private Integer escolaridade;
	
	@Column(name = "TP_GENERO")
	private Integer genero;
	
	@Column(name = "TP_ESFERA")
	private Integer esfera;
	
	@Column(name = "TP_PODER")
	private Integer poder;

    @Column(name = "FL_FUNCAO_COMISSIONADA")
    @Convert(converter = SimNaoBooleanConverter.class)
    private Boolean temFuncaoComissionada;
	
	@Column(name = "DS_FUNCAO_COMISSIONADA")
	private String funcaoComissionada;

	
   
}

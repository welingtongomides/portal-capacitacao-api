package br.gov.rj.pcapacitacao.model.entity;

import java.time.LocalDateTime;

import org.hibernate.envers.Audited;
import org.springframework.data.annotation.CreatedDate;

import br.gov.rj.pcapacitacao.model.converter.SimNaoBooleanConverter;
import br.gov.rj.pcapacitacao.model.converter.TipoArquivoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TB_ARQUIVO", schema = "PORTAL_CAPACITACAO")
@Audited
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArquivoEntity {

	@Id
	@SequenceGenerator(name = "ARQUIVO_SEQ_GENERATOR", sequenceName = "SQ_TBARQUIVO", allocationSize = 1, initialValue = 1, schema = "PORTAL_CAPACITACAO")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ARQUIVO_SEQ_GENERATOR")
	@Column(name = "ID_ARQUIVO", unique = true, nullable = false, precision = 20)
	private Long id;

	@Column(name = "NM_ARQUIVO",length = 255)
	private String nome;

	@Column(name = "VL_TAMANHO_ARQUIVO",length = 255)
	private Long tamanho;

	@Column(name = "DS_CONTENT_TYPE")
	private String contentType;

	@Lob
	@Column(name = "DS_ARQUIVO_BLOB")
	private byte[] arquivo;

	@CreatedDate
	@Column(name = "DT_CADASTRO")
	private LocalDateTime dataCadastro;

	@Column(name = "TP_ARQUIVO")
	@Convert(converter = TipoArquivoEnumConverter.class)
	private TipoArquivoEnum tipo;

	@Column(name = "FL_TEMPORARIO", nullable = false)
	@Convert(converter = SimNaoBooleanConverter.class)
	private Boolean isTemporario = false;


	@PrePersist
	public void addDataCadastro() {
		if (this.dataCadastro == null) {
			this.dataCadastro = LocalDateTime.now();
		}
	}

}

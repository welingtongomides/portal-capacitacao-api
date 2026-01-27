package br.gov.rj.pcapacitacao.model.dto.certificado;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CertificadoDto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String nomeUsuario;
	private String tituloCurso;
	private Integer cargaHoraria;
	private LocalDateTime dataConclusao;
	private BigDecimal valorNotaFinal;

}

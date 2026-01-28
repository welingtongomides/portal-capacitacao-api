package br.gov.rj.pcapacitacao.model.dto.certificado;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import br.gov.rj.pcapacitacao.service.utils.DataExtensoUtil;
import br.gov.rj.pcapacitacao.service.utils.NumeroExtensoUtil;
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
	private BigDecimal valorNotaFinal;
	private LocalDateTime dataConclusao;
	private LocalDateTime dataInicio;
	private String qrCode;
	
	private List<String> modulos;

	public String getNomeUsuarioMaiusculo() {
		if(nomeUsuario != null) {
			return nomeUsuario.toUpperCase();
		}
		return null;
	} 
	 
	public String getCargaHorariaPorExtenso() {
		if(cargaHoraria != null) {
			return NumeroExtensoUtil.formatarNumeroPorExtenso(cargaHoraria);
		}
		return null;
	}
	
	public String getDataConclusaoPorExtenso() {
		if(dataConclusao != null) {
			return DataExtensoUtil.formatarDataPorExtenso(dataConclusao);
		}
		return null;
	} 
} 

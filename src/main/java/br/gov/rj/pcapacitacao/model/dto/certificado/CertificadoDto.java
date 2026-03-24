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
	private String subsecretario;
	private String superintendente;
	private String tituloCurso;
	private Integer cargaHoraria;
	private BigDecimal valorNotaFinal;
	private LocalDateTime dataConclusao;
	private LocalDateTime dataInicio;
	private String numeroControle;
	private String qrCode;
	private String urlValidacao;
	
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
	
	public String getDataInicioString() {
		return  DataExtensoUtil.dataToString(dataInicio);
	}
	
	public String getDataAtualString() {
		return  DataExtensoUtil.dataToString(LocalDateTime.now());
	}
	
	public String getDataConclusaoString() {
		return  DataExtensoUtil.dataToString(dataConclusao);
	}
		
	public String getDataConclusaoPorExtenso() {
		if(dataConclusao != null) {
			return DataExtensoUtil.formatarDataPorExtenso(dataConclusao);
		}
		return null;
	} 
	
	
} 

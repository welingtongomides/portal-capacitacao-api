package br.gov.rj.pcapacitacao.model.dto.parametros;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParametroRespDto {
	
	private String sigla;
	private String descricao;
	private String valor;
	private String valorPadrao;
	private LocalDateTime dataAtualizacao;
	private String usuario;

}

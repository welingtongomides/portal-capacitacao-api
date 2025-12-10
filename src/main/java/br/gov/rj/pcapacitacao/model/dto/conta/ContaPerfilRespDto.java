package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;
import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaPerfilRespDto implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private String idKeyCloak;

	private TipoStatusPerfilEnum status;

	private LocalDate dataStatus;

	private Boolean habilitado;

	private LocalDate dataHabilitado;

	private String motivoRejeicao;
	
}

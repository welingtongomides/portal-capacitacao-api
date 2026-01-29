package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaCursoFavoritoFiltroDto implements Serializable {

	private static final long serialVersionUID = 1L;

	@NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
	
    @NotNull
	private Long idConta;

}

package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;
import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.enums.TipoStatusPerfilEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaFiltroDto implements Serializable {

	private static final long serialVersionUID = 1L;

	@NotNull
    private Integer pageSize;
    @NotNull
    private Integer pageNumber;
    private String sortColumn;
    private String sortDirection;
	
	private String cpf;
	private String nomeUsuario;
	private String emailUsuario;
	private Boolean habilitado;
	
	private LocalDate dataInicio;
	private LocalDate dataFim;

}

package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaListDto implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long idConta;

	private String idKeyCloak;

	private String nomeUsuario;

	private String emailUsuario;

	private String cpf;

	private Boolean habilitado;

	private LocalDate dataCadastro;
	
	private Boolean podeHabilitar;

}

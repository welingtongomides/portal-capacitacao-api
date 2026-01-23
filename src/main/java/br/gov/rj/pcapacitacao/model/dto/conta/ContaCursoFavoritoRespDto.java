package br.gov.rj.pcapacitacao.model.dto.conta;

import java.io.Serializable;
import java.time.LocalDate;

import br.gov.rj.pcapacitacao.model.dto.curso.CursoRespDto;
import br.gov.rj.pcapacitacao.model.enums.TipoEscolaridadeEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoEsferaEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoGeneroEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoPoderEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoVinculoEnum;
import br.gov.rj.pcapacitacao.model.enums.UnidadeFederativaEnum;
import br.gov.rj.pcapacitacao.service.utils.validation.CPF;
import br.gov.rj.pcapacitacao.service.utils.validation.OnlyNumbers;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContaCursoFavoritoRespDto implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private ContaRespDto conta;
	
	private CursoRespDto curso;

}

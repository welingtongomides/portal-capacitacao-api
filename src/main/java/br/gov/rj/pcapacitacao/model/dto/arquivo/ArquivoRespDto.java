package br.gov.rj.pcapacitacao.model.dto.arquivo;

import java.time.LocalDateTime;

import br.gov.rj.pcapacitacao.model.converter.TipoArquivoEnumConverter;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArquivoRespDto {


	private Long id;
	private String nome;
	private LocalDateTime dataCadastro;
	private TipoArquivoEnum tipo;
	private Boolean isTemporario = false;

}

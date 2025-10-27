package br.gov.rj.pcapacitacao.model.dto;

import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArquivoReqDto {

	private Long id;

    private String nome;

    private String descricao;

    private TipoArquivoEnum tipo;

    private String url;

}

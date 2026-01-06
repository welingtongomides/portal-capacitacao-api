package br.gov.rj.pcapacitacao.model.dto.arquivo;

import java.time.LocalDateTime;

import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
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
	private String contentType;
	private LocalDateTime dataCadastro;
	private TipoArquivoEnum tipo;
	private Boolean isTemporario = false;
	private Long tamanho;
	private byte[] imagem;

	public ArquivoRespDto(Long id) {
		this.id = id;
	}
}

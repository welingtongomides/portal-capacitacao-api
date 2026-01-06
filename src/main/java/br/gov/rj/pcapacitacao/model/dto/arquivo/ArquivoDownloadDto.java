package br.gov.rj.pcapacitacao.model.dto.arquivo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ArquivoDownloadDto {
	
 private String nome;
 
 private byte[] arquivo;
 
}

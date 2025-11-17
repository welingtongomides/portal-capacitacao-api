package br.gov.rj.pcapacitacao.model.dto;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoTipologiaRespDto {
	
    private Long idCurso;
    private String tituloCurso;
    private Long cargaHoraria;
    private Long idTipologia;

}

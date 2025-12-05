package br.gov.rj.pcapacitacao.model.dto.inscricao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InscricaoItemListRespDto {
    private Long id;
    private Long idTurma;
    private Long idCurso;
    private Long andamento;
    private Integer statusInscricao;
    private Integer tipoInscricao;
    private String tituloCurso;
    private Long cargaHoraria;

}

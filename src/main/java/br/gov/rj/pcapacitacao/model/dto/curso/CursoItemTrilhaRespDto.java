package br.gov.rj.pcapacitacao.model.dto.curso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoItemTrilhaRespDto {
    private Long id;
    private String tituloCurso;
    private Long cargaHoraria;
    private Integer tipoInscricao;
    private Integer modalidade;
    private Integer statusCurso;
    private String descricao;
    private Integer prazoConclusao;
    private byte[] imagem;
    private Boolean favoritado;
}

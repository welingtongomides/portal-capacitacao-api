package br.gov.rj.pcapacitacao.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CursoReqDto {

    private Long idCurso;
    private Integer statusCurso;
    private String tituloCurso;
    private String descricaoCurso;
    private Integer cargaHoraria;
    private Integer prazoConclusao;
    private Integer tipoInscricao;
    private Boolean suspensaoAbandono;
    private Integer modalidade;
    private Boolean publicado;
    private Integer idArquivoImagemCapa;
    private Integer periodoCancelamento;
    private String conteudo;
    
}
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
public class CursoRespDto {
	
    private Integer idCurso;
    private Integer statusCurso;
    private String tituloCurso;
    private String descricaoCurso;
    private Integer cargaHoraria;
    private Integer prazoConclusao;
    private Integer tipoInscricao;
    private String suspensaoAbandono;
    private Integer modalidade;
    private Boolean publicado;
    private ArquivoRespDto arquivoImagemCapa;
    private Integer periodoCancelamento;
    private String conteudo;

}

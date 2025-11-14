package br.gov.rj.pcapacitacao.model.dto;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoRespDto {
	
    private Long id;
    private StatusCursoEnum statusCurso;
    private String tituloCurso;
    private String descricaoCurso;
    private Integer cargaHoraria;
    private Integer prazoConclusao;
    private TipoInscricaoCursoEnum tipoInscricao;
    private String suspensaoAbandono;
    private ModalidadeCursoEnum modalidade;
    private Boolean publicado;
    private ArquivoRespDto arquivoImagemCapa;
    private Integer periodoCancelamento;
    private String conteudo;

}

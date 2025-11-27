package br.gov.rj.pcapacitacao.model.dto.curso;

import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.tipologia.TipologiaRespDto;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoRespDto {
	
    private Long id;
    private String tituloCurso;
    private StatusCursoEnum statusCurso;
    private Integer cargaHoraria;
    private Boolean publicado;
    private ModalidadeCursoEnum modalidade;
    private Integer prazoConclusao;
    private TipoInscricaoCursoEnum tipoInscricao;
    private Boolean suspensaoAbandono;
    private ArquivoRespDto arquivoImagemCapa;
    private Integer periodoCancelamento;
    private String descricaoCurso;
    private String conteudo;
    private Integer quantidadeVagas;
    private List<TipologiaCursoRespDto> tipologias;

}

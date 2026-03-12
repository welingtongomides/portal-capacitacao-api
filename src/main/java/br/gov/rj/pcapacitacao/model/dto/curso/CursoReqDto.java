package br.gov.rj.pcapacitacao.model.dto.curso;

import java.util.List;

import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.StatusCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoInscricaoCursoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CursoReqDto {

    private Long id;

    @NotNull
    private StatusCursoEnum statusCurso;

    @NotBlank
    private String tituloCurso;

    @NotBlank
    private String descricaoCurso;

    @NotNull
    private Integer cargaHoraria;

    @NotNull
    private Integer prazoConclusao;

    @NotNull
    private TipoInscricaoCursoEnum tipoInscricao;

    @NotNull
    private Boolean suspensaoAbandono;

    @NotNull
    private ModalidadeCursoEnum modalidade;

    @NotNull
    private Boolean publicado;

    @NotNull
    private Long idArquivoImagemCapa;

    private Integer periodoCancelamento;

    private String conteudo;

    private Integer quantidadeVagas;
    private List<Long> tipologias;

    private List<Long> mantenedores;
    private Integer numDiasBloqueioInscricao;

}

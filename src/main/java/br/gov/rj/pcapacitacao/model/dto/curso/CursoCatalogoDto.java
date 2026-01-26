package br.gov.rj.pcapacitacao.model.dto.curso;

import java.math.BigDecimal;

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
public class CursoCatalogoDto {
	
    private Long id;
    private String tituloCurso;
    private String descricaoCurso;
    private Integer prazoConclusao;
    private Integer cargaHoraria;
    private TipoInscricaoCursoEnum tipoInscricao;
    private ModalidadeCursoEnum modalidade;
    private StatusCursoEnum statusCurso;
    private Long idArquivoImagemCapa;
    private BigDecimal nota;
    private Boolean favoritado;
 
}

package br.gov.rj.pcapacitacao.model.dto.aula;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AulaRespDto {

    private Long id;
    private Long idModulo;
    private String titulo;
    private String horarioInicio;
    private String horarioFim;
    private LocalDate dataInicio;
    private String descricao;
    private Boolean publicado;
    private Integer ordenacao;
    private List<AulaConteudoRespDto> conteudos;

}

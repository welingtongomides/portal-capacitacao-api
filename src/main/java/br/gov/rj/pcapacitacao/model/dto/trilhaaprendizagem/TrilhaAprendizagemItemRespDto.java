package br.gov.rj.pcapacitacao.model.dto.trilhaaprendizagem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TrilhaAprendizagemItemRespDto {
    private Long id;
    private String titulo;
    private String descricao;
    private String curso;
    private Integer cargaHoraria;
    private Boolean publicado;
    private Long ordenacao;
    private Long idArquivo;
    private byte[] arquivo;
}

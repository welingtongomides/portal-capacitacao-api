package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProgessoModulo {

    private Long idModulo;
    private String tituloModulo;
    private List<ProgressoAula> aulas;
    private List<ProgressoAvaliacao> avaliacoes;

    public List<ProgressoAula> getAulas() {
        if (aulas == null) {
            this.aulas = new ArrayList<>();
        }
        return aulas;
    }

    public List<ProgressoAvaliacao> getAvaliacoes() {
        if (avaliacoes == null) {
            this.avaliacoes = new ArrayList<>();
        }
        return avaliacoes;
    }
}

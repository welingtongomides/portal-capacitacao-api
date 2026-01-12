package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProgressoAula {

    private Long idAula;
    private String tituloAula;
    private Boolean concluido;
    private List<ProgressoAulaMaterialApoio> materiaisApoio;

    public List<ProgressoAulaMaterialApoio> getMateriaisApoio() {
        if (materiaisApoio == null) {
            materiaisApoio = new ArrayList<>();
        }
        return materiaisApoio;
    }
}

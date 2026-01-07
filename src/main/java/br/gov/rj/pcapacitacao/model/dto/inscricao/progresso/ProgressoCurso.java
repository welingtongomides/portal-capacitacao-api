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
public class ProgressoCurso {

    private Long idCurso;
    private String tituloCurso;
    private List<ProgessoModulo> modulos;

    public List<ProgessoModulo> getModulos() {
        if (modulos == null) {
            this.modulos = new ArrayList<>();
        }

        return modulos;
    }
}

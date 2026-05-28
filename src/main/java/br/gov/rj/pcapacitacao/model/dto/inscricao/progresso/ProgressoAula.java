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
public class ProgressoAula {

    private Long idAula;
    private String tituloAula;
    private Boolean concluido;
    /** Indica se a aula possui páginas publicadas — usado para inserir o passo "Páginas" na navegação do aluno. */
    private Boolean temPaginas;
    private List<ProgressoAulaMaterialApoio> materiaisApoio;
    private List<ProgressoAulaLinks> linksVideosExterno;

    public List<ProgressoAulaMaterialApoio> getMateriaisApoio() {
        if (materiaisApoio == null) {
            materiaisApoio = new ArrayList<>();
        }
        return materiaisApoio;
    }

    public List<ProgressoAulaLinks> getLinksVideosExterno() {
        if(this.linksVideosExterno == null){
            this.linksVideosExterno = new ArrayList<>();
        }
        return linksVideosExterno;
    }
}

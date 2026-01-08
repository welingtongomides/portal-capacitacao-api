package br.gov.rj.pcapacitacao.model.dto.inscricao.progresso;


import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProgressoAulaMaterialApoio {

    private Long idArquivo;
    private String nmArquivo;
    private TipoConteudoAulaEnum tipoConteudoAula;
}

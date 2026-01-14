package br.gov.rj.pcapacitacao.model.dto.inscricao;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
public class RegistrarAvaliacaoRespDto {

    private Long idInscricao;
    private Long idAvaliacao;
    private List<RegistrarAvaliacaoQuestaoRespDto> respostas;

    public List<RegistrarAvaliacaoQuestaoRespDto> getRespostas() {
        if (this.respostas == null){
            this.respostas = new ArrayList<RegistrarAvaliacaoQuestaoRespDto>();
        }
        return this.respostas;
    }

    public RegistrarAvaliacaoRespDto(Long idInscricao, Long idAvaliacao) {
        this.idInscricao = idInscricao;
        this.idAvaliacao = idAvaliacao;
    }
}

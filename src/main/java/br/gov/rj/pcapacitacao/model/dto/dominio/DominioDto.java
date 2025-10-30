package br.gov.rj.pcapacitacao.model.dto.dominio;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DominioDto {

    @Schema(description = "Chave do domínio (nome do Enum)")
    private String chave;

    @Schema(description = "ID do domínio")
    private Object codigo;

    @Schema(description = "Descrição do domínio")
    private String descricao;

}

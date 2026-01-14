package br.gov.rj.pcapacitacao.model.dto.comentario;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ComentarioRespDto {
    private Long id;
    private String comentario;
    private String nome;
    private String cpf;
    private LocalDateTime dataComentario;
    private Integer valorNota;

}

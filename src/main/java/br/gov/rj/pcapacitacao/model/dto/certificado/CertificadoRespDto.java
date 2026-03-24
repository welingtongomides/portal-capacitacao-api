package br.gov.rj.pcapacitacao.model.dto.certificado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CertificadoRespDto {
    private Long idInscricao;
    private String nome;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal notaFinal;
    private List<ModuloCertificadoRespDto> modulos;
}

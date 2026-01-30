package br.gov.rj.pcapacitacao.model.dto.certificado;

import br.gov.rj.pcapacitacao.config.annotations.Dominio;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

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

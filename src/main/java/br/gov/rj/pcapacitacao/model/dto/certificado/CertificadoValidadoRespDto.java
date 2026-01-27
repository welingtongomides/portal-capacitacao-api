package br.gov.rj.pcapacitacao.model.dto.certificado;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CertificadoValidadoRespDto {
    private String result;
    private byte[] certificado;
}

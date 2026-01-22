package br.gov.rj.pcapacitacao.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Data
public class CertificadoService {
    public byte[] gerar(Long id) {
        return null;
    }

    public byte[] obter(Long id) {
        return null;
    }

    public String validar(String cpf, String controle) {
        return null;
    }
}

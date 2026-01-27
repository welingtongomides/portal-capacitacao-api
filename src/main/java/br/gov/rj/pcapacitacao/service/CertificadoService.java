package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.PortalCapacitacaoApiApplication;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.repository.ContaRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Data
public class CertificadoService {
    @Autowired
    InscricaoService inscricaoService;
    @Autowired
    QrCodeService qrCodeService;

    InscricaoCursoRepository inscricaoCursoRepository;
    ContaRepository contaRepository;

    public byte[] gerar(Long id) throws NegocioException, ApplicationException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));
        String enderecoValidacao = getEnderecoValidacao();
        String codigoControle = "RORORORORZLFADLLADLDLSLÇ";


        try {
            byte[] qrCodeBytes = qrCodeService.generateQrCode(enderecoValidacao, 150, 150);
        } catch (Exception e) {
            throw new ApplicationException("Falha ao gerar certificado");
        }

        inscricao.setNumeroControle(codigoControle);

        inscricao = inscricaoCursoRepository.save(inscricao);
        
        return null;
    }

    private String getEnderecoValidacao() throws ApplicationException {
        ConfigurableApplicationContext ctx = SpringApplication.run(PortalCapacitacaoApiApplication.class, null);
        Environment env = ctx.getEnvironment();
        String enderecoValidacao;

        try {
            enderecoValidacao = String.format("%s:%s//%s%s", InetAddress.getLocalHost().getHostAddress(),
                    env.getProperty("server.port"),
                    (env.getProperty("server.servlet.context-path") != null
                            && !env.getProperty("server.servlet.context-path").equals("/")
                            ? env.getProperty("server.servlet.context-path")
                            : ""),
                    "/documento/validar");
        } catch (Exception e) {
            throw new ApplicationException("Falha ao gerar certificado");
        }

        return enderecoValidacao;
    }

    public byte[] obter(Long id) throws NegocioException {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(id).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));

        return null;
    }

    public String validar(String controle) {
        String docInvalido = "Documento invalido";

        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findByNuControle(controle);
        if (inscricao == null) {
            return docInvalido;
        }

        return "Documento válido";
    }
}

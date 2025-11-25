package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class MailService {
    private final Log logger = LogFactory.getLog(this.getClass());

    @Value("${spring.mail.server}")
    private String mailServer;
    @Value("${spring.mail.port}")
    private String mailPort;
    @Value("${spring.mail.user}")
    private String mailUser;
    @Value("${spring.mail.passwd}")
    private String mailPasswd;

    public JavaMailSender getJavaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        mailSender.setHost(mailServer);
        mailSender.setPort(Integer.valueOf(mailServer));
        mailSender.setUsername(mailUser);
        mailSender.setPassword(mailPasswd);

        return mailSender;
    }

    public void enviarEmail(String remetente, String emailDestinatario, String assunto, String texto) throws ApplicationException {
        JavaMailSender mailSender = getJavaMailSender();
        MimeMessage mensagem = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mensagem, true, "UTF-8");
            helper.setFrom(remetente);
            helper.setTo(emailDestinatario);
            helper.setSubject(assunto);
            helper.setText(texto, true);
            mailSender.send(mensagem);
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new ApplicationException("Falha ao enviar e-mail");
        }
    }
}

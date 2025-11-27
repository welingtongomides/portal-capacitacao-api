package br.gov.rj.pcapacitacao.service;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.Properties;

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
        mailSender.setPort(Integer.valueOf(mailPort));
        mailSender.setUsername(mailUser);
        mailSender.setPassword(mailPasswd);

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");

        return mailSender;
    }

    public void enviarEmail(String remetente, String emailDestinatario, String assunto, String texto) throws ApplicationException {
        JavaMailSender mailSender = getJavaMailSender();
        SimpleMailMessage  mensagem = new SimpleMailMessage();
        try {
            mensagem.setFrom(remetente);
            mensagem.setTo(emailDestinatario);
            mensagem.setSubject(assunto);
            mensagem.setText(texto);
            mailSender.send(mensagem);
        } catch (MailException ex) {
            logger.error(ex.getMessage());
            throw new ApplicationException("Falha ao conectar ao servidor de email");
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new ApplicationException("Falha ao enviar e-mail");
        }
    }
}

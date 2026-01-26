package br.gov.rj.pcapacitacao.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.InetAddress;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import br.gov.rj.pcapacitacao.PortalCapacitacaoApiApplication;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.core.env.Environment;

@Service
@AllArgsConstructor
@Data
public class CertificadoService {
    
	public static final String TEMPLATE_CERTIFICADO_FRENTE = "template/frente.html"; 
	public static final String TEMPLATE_CERTIFICADO_VERSO = "template/verso.html"; 
	
	private final ResourceLoader resourceLoader;
	private final InscricaoCursoRepository inscricaoCursoRepository;
	
	public ByteArrayResource gerarCertificado(Long idInscricao) throws Exception {
        String htmlFrente = templateToString(TEMPLATE_CERTIFICADO_FRENTE);
        String htmlVerso = templateToString(TEMPLATE_CERTIFICADO_VERSO);

        //Consulta conta
        //Inscricao
        //Modulos
        
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();

            renderer.setDocumentFromString(htmlFrente, null);
            renderer.layout();
            renderer.createPDF(outputStream, false); 

            renderer.setDocumentFromString(htmlVerso, null);
            renderer.layout();
            renderer.writeNextDocument(); 

            renderer.finishPDF();
  
            return new ByteArrayResource(outputStream.toByteArray());
        }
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

	
    private String templateToString(String template) throws Exception {

        ResourceLoader resourceLoader = new DefaultResourceLoader();
        Resource resource = resourceLoader.getResource(template);

        return resourceToString(resource);
    }
   
    private static String resourceToString(Resource resource) throws Exception {
        Reader reader = new InputStreamReader(resource.getInputStream());
        return FileCopyUtils.copyToString(reader);

    }
       
    public ByteArrayResource obter(Long id) {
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

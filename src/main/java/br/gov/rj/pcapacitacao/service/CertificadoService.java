package br.gov.rj.pcapacitacao.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.Reader;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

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
     
    public String validar(String cpf, String controle) {
        return null;
    }
}    

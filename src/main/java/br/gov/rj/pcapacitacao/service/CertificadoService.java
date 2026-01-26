package br.gov.rj.pcapacitacao.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayOutputStream;
import org.openpdf.text.DocumentException;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.springframework.core.io.Resource;
import org.springframework.util.FileCopyUtils;
import org.springframework.core.io.ResourceLoader;


import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class CertificadoService {
    
	private final ResourceLoader resourceLoader;
	
	public ByteArrayResource gerar(Long id) throws Exception {
    	// 1. Carregar o conteúdo dos arquivos HTML da pasta resources/documentos
        String htmlFrente = lerArquivoHtml("classpath:template/frente.html");
        String htmlVerso = lerArquivoHtml("classpath:template/verso.html");

        // 2. Definir a Base URL para que o Renderer encontre as imagens (fundo.png, qrcode.png)
        // Isso assume que as imagens estão na mesma pasta que os HTMLs
        String baseUrl = resourceLoader.getResource("classpath:template/").getURL().toString();

        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();

            // --- PÁGINA 1 (FRENTE) ---
            renderer.setDocumentFromString(htmlFrente, baseUrl);
            renderer.layout();
            // O parâmetro 'false' no createPDF mantém o documento aberto para a próxima página
            renderer.createPDF(outputStream, false); 

            // --- PÁGINA 2 (VERSO) ---
            renderer.setDocumentFromString(htmlVerso, baseUrl);
            renderer.layout();
            // Adiciona este novo documento como a próxima página do PDF existente
            renderer.writeNextDocument(); 

            // Finaliza o processamento do PDF
            renderer.finishPDF();

            return new ByteArrayResource(outputStream.toByteArray());
        }
    }

    private String lerArquivoHtml(String path) throws Exception {
        Resource resource = resourceLoader.getResource(path);
        byte[] bdata = FileCopyUtils.copyToByteArray(resource.getInputStream());
        return new String(bdata, StandardCharsets.UTF_8);
    }

    public ByteArrayResource obter(Long id) {
        return null;
    }

    public String validar(String cpf, String controle) {
        return null;
    }
}

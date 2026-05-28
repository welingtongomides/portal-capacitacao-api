package br.gov.rj.pcapacitacao.service;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoDto;
import br.gov.rj.pcapacitacao.model.dto.certificado.CertificadoRespDto;
import br.gov.rj.pcapacitacao.model.dto.certificado.ModuloCertificadoRespDto;
import br.gov.rj.pcapacitacao.model.dto.curso.MeusCertificadosReqDto;
import br.gov.rj.pcapacitacao.model.dto.inscricao.InscricaoItemListRespDto;
import br.gov.rj.pcapacitacao.model.entity.ContaEntity;
import br.gov.rj.pcapacitacao.model.entity.CursoEntity;
import br.gov.rj.pcapacitacao.model.entity.InscricaoCursoEntity;
import br.gov.rj.pcapacitacao.model.entity.ModuloEntity;
import br.gov.rj.pcapacitacao.model.entity.TurmaEntity;
import br.gov.rj.pcapacitacao.model.enums.StatusAndamentoCursoEnum;
import br.gov.rj.pcapacitacao.model.mapper.InscricaoCursoMapper;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.service.utils.GeradorQRCodeUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Data
public class CertificadoService {
    
	private final Configuration freemarkerConfig;
	private final InscricaoCursoRepository inscricaoCursoRepository;
	private final ModuloRepository moduloRepository;
	private final ParametroService parametroService;
	private final GeradorPDFService geradorPDFService;
	private final InscricaoCursoMapper mapper;
	
	public static final String TEMPLATE_CERTIFICADO_FRENTE = "template/certificadoFrente.html"; 
	public static final String TEMPLATE_CERTIFICADO_VERSO = "template/certificadoVerso.html"; 
	public static final String ENDERECO_VALIDACAO= "/documento/validar"; 

	@Transactional(rollbackFor = Exception.class)
	public ByteArrayResource gerarCertificado(Long idInscricao) throws Exception {
        String templateHtmlFrente = geradorPDFService.templateToString(TEMPLATE_CERTIFICADO_FRENTE);
        String templateHtmlVerso = geradorPDFService.templateToString(TEMPLATE_CERTIFICADO_VERSO);

        CertificadoDto certificadoDto =  gerarCertificadoDto(idInscricao);
        Map<String, Object> model = new HashMap<>();
        model.put("certificado", certificadoDto);

        Template templateFrente = new Template("FrenteCertificado", templateHtmlFrente, freemarkerConfig);
        String conteudoHtmlFrente = FreeMarkerTemplateUtils.processTemplateIntoString(templateFrente, model);

        Template templateVerso = new Template("VersoCertificado", templateHtmlVerso, freemarkerConfig);
        String conteudoHtmlVerso = FreeMarkerTemplateUtils.processTemplateIntoString(templateVerso, model);
        
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();

            renderer.setDocumentFromString(conteudoHtmlFrente, null);
            renderer.layout();
            renderer.createPDF(outputStream, false); 

            renderer.setDocumentFromString(conteudoHtmlVerso, null);
            renderer.layout();
            renderer.writeNextDocument(); 

            renderer.finishPDF();
  
            return new ByteArrayResource(outputStream.toByteArray());
        }
    }  
  
	private CertificadoDto gerarCertificadoDto(Long idInscricao) throws Exception {

		InscricaoCursoEntity inscricao = inscricaoCursoRepository.findById(idInscricao).orElseThrow(() -> new NegocioException(MessageKeyEnum.MSG061));

		validarEmissaoCertificado(inscricao);
		
		CertificadoDto certificadoDto = new CertificadoDto(); 
		ContaEntity conta = inscricao.getConta(); 
		CursoEntity curso = inscricao.getTurma().getCurso();
		List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());
		
		certificadoDto.setNomeUsuario(conta.getNomeUsuario());
		certificadoDto.setCargaHoraria(curso.getCargaHoraria());
		certificadoDto.setTituloCurso(curso.getTituloCurso());

		certificadoDto.setDataConclusao(inscricao.getDataConclusao());
		certificadoDto.setDataInicio(inscricao.getDataInicio());
		certificadoDto.setValorNotaFinal(inscricao.getValorNotaFinal());
		certificadoDto.setSubsecretario(geradorPDFService.obterNomeSubsecretario());
		certificadoDto.setSuperintendente(geradorPDFService.obterNomeSuperintendente());
		certificadoDto.setUrlValidacao(geradorPDFService.getEnderecoValidacao(ENDERECO_VALIDACAO));
		
		if(modulos != null && !modulos.isEmpty()) {
			certificadoDto.setModulos(new ArrayList<String>());
			modulos.stream().forEach(modulo -> {
				certificadoDto.getModulos().add(modulo.getTitulo().toUpperCase());
			});
		}
		
		String numeroControle = gerarNumeroControle(inscricao);
		String enderecoValidacao = geradorPDFService.getEnderecoValidacaoComNumeroControle(ENDERECO_VALIDACAO,numeroControle);
		String qrCode = GeradorQRCodeUtil.gerarQRCodeBase64(enderecoValidacao);
		certificadoDto.setQrCode(qrCode);
		certificadoDto.setNumeroControle(numeroControle);
		
		return certificadoDto;
	}
    
	private String gerarNumeroControle(InscricaoCursoEntity inscricao) {
		 if(inscricao.getNumeroControle() != null) {
			 return inscricao.getNumeroControle();
		 }

		 String numeroControle;
		 boolean jaExiste = false;
		 
		 do {
		
		    numeroControle = geradorPDFService.gerarNumeroControle();
			jaExiste = inscricaoCursoRepository.findByNuControle(numeroControle) != null;
		 
		 } while (jaExiste);
		 
		 inscricao.setNumeroControle(numeroControle);
		 inscricaoCursoRepository.save(inscricao);
		 
		 inscricaoCursoRepository.findByNuControle(numeroControle);
		 
		 return numeroControle;
	}
	
    private void validarEmissaoCertificado(InscricaoCursoEntity inscricao) throws NegocioException {
    	if(!inscricao.getStatusAndamento().getCodigo().equals(StatusAndamentoCursoEnum.CONCLUIDO.getCodigo())){
    		throw new NegocioException(MessageKeyEnum.MSG070);
    	}
    }

    public Boolean validar(String controle) {
        InscricaoCursoEntity inscricao = inscricaoCursoRepository.findByNuControle(controle);
        if (inscricao == null) {
            return false;
        }
        return true;
    }

    public List<InscricaoItemListRespDto> obterMeusCertificados(MeusCertificadosReqDto dto) {
        DynamicParameters parameters = DynamicParameters.get();

        parameters.append("idConta", dto.getIdConta());
        parameters.append("idCurso", dto.getIdCurso());

        List<InscricaoItemListRespDto> itens = mapper.toMapItemList(inscricaoCursoRepository.findNative("meus-certificados", parameters));

        return itens;
    }

	public CertificadoRespDto obter(String controle) throws RecursoNaoEncontradoException {
		InscricaoCursoEntity inscricao = inscricaoCursoRepository.findByNuControle(controle);

		if (inscricao == null) {
			throw new RecursoNaoEncontradoException();
		}

		TurmaEntity turma = inscricao.getTurma();
		CursoEntity curso = inscricao.getTurma().getCurso();
		ContaEntity conta = inscricao.getConta();
		ModuloCertificadoRespDto moduloCertificado;

		List<ModuloEntity> modulos = moduloRepository.buscarModulosPublicados(curso.getId());
		CertificadoRespDto dto = new CertificadoRespDto();
		dto.setModulos(new ArrayList<>());
		dto.setIdInscricao(inscricao.getId());
		dto.setNome(conta.getNomeUsuario());
		dto.setDataInicio(inscricao.getDataInicio().toLocalDate());
		dto.setDataFim(inscricao.getDataConclusao().toLocalDate());
		dto.setNotaFinal(inscricao.getValorNotaFinal());

		for (ModuloEntity modulo : modulos) {
			moduloCertificado = new ModuloCertificadoRespDto();
			moduloCertificado.setId(modulo.getId());
			moduloCertificado.setNome(modulo.getTitulo());
			dto.getModulos().add(moduloCertificado);
		}

		return dto;
	}
}

package br.gov.rj.pcapacitacao.service;

import static java.lang.Boolean.FALSE;
import static java.lang.Boolean.TRUE;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.enums.TipoArquivoEnum;
import br.gov.rj.pcapacitacao.model.mapper.ArquivoMapper;
import br.gov.rj.pcapacitacao.repository.ArquivoRepository;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ArquivoService {

    @Autowired
    private ArquivoRepository repository;

    @Autowired
    private ArquivoMapper mapper;

    private static final Integer QTD_DIAS_ARQUIVOS_TEMPORARIOS_ARMAZENADOS = 1;

    /**
     * Este SCHEDULE é responsável por limpar os arquivos temporários da tabela de arquivos.
     * Executa todos os dias à meia-noite (00:00)
     */
    @Scheduled(cron = "0 0 0 * * *") // segundo, minuto, hora, dia, mês, dia-da-semana
    @Transactional
    public void limpaArquivosTemporarios() {
        repository.deletaArquivosTemporarios(QTD_DIAS_ARQUIVOS_TEMPORARIOS_ARMAZENADOS);
    }

    public List<ArquivoRespDto> enviaArquivosPreUpload(List<MultipartFile> arquivosMultipart) throws NegocioException {
        List<ArquivoEntity> arquivos = new ArrayList<>();

        for (MultipartFile arquivo : arquivosMultipart) {
            ArquivoEntity arquivoEntity = new ArquivoEntity();

            try {
                arquivoEntity.setArquivo(arquivo.getBytes());
                arquivoEntity.setTamanho(arquivo.getSize());
                arquivoEntity.setContentType(arquivo.getContentType());
            } catch (Exception e) {
                throw new NegocioException(MessageKeyEnum.MSG039);
            }

            arquivoEntity.setNome(arquivo.getOriginalFilename());
            arquivoEntity.setDataCadastro(LocalDateTime.now());
            arquivoEntity.setTipo(resolveTipoArquivo(arquivo.getContentType()));
            arquivoEntity.setIsTemporario(TRUE);

            arquivos.add(arquivoEntity);
        }

        List<ArquivoEntity> arquivosSalvos = repository.saveAll(arquivos);
        return mapper.toMapArquivoRespDto(arquivosSalvos);
    }

    public ArquivoRespDto enviarArquivo(MultipartFile arquivo) throws NegocioException {
        ArquivoEntity arquivoEntity = new ArquivoEntity();

        try {
            arquivoEntity.setArquivo(arquivo.getBytes());
            arquivoEntity.setTamanho(arquivo.getSize());
        } catch (Exception e) {
            throw new NegocioException(MessageKeyEnum.MSG039);
        }

        arquivoEntity.setNome(arquivo.getOriginalFilename());
        arquivoEntity.setDataCadastro(LocalDateTime.now());
        arquivoEntity.setTipo(resolveTipoArquivo(arquivo.getContentType()));
        arquivoEntity.setContentType(arquivo.getContentType());
        arquivoEntity.setIsTemporario(TRUE);

        return mapper.toMapArquivoRespDto(repository.save(arquivoEntity));
    }

    public ArquivoEntity confirmaArquivoUpload(Long idArquivo) throws ApplicationException {
        Optional<ArquivoEntity> arquivoEntityOptional = repository.findById(idArquivo);
        if (arquivoEntityOptional.isEmpty()) {
            throw new RecursoNaoEncontradoException();
        }

        ArquivoEntity arq = arquivoEntityOptional.get();
        arq.setIsTemporario(FALSE);
        return repository.save(arq);
    }

    public List<ArquivoEntity> confirmaArquivoUpload(List<Long> idArquivos) {
        List<ArquivoEntity> arquivos = repository.findAllById(idArquivos);
        for (ArquivoEntity arquivoEntity : arquivos) {
            arquivoEntity.setIsTemporario(FALSE);
        }

        return repository.saveAll(arquivos);
    }

    public ArquivoRespDto obterArquivo(Long idArquivo) throws ApplicationException {
        ArquivoEntity entity = repository.findById(idArquivo).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toMapArquivoRespDto(entity);
    }

    @Cacheable( cacheNames = "arquivo", key = "#idArquivo")
    public ArquivoEntity obterArquivoEntidade(Long idArquivo) throws ApplicationException {
        ArquivoEntity entity = repository.findById(idArquivo).orElseThrow(RecursoNaoEncontradoException::new);
        return entity;
    }
    public List<ArquivoEntity> obterArquivosEntidade(List<Long> idArquivos) throws ApplicationException {
        return repository.findAllById(idArquivos);
    }

    public void excluirArquivo(Long idArquivo) throws RecursoNaoEncontradoException {
        Optional<ArquivoEntity> arquivoEntityOptional = repository.findById(idArquivo);
        if (arquivoEntityOptional.isEmpty()) {
            throw new RecursoNaoEncontradoException();
        }

        repository.deleteById(idArquivo);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void remover(Long id) throws ApplicationException {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException();
        }
        repository.deleteById(id);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void remover(List<Long> ids) throws ApplicationException {
        repository.deleteAllById(ids);
    }

    public TipoArquivoEnum resolveTipoArquivo(String contentType) {
        if (contentType.contains("audio")) {
            return TipoArquivoEnum.AUDIO;
        }
        if (contentType.contains("video")) {
            return TipoArquivoEnum.VIDEO;
        }
        if (contentType.contains("image")) {
            return TipoArquivoEnum.IMAGEM;
        }
        return TipoArquivoEnum.DOCUMENTO;
    }

}

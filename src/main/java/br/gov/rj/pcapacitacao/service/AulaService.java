package br.gov.rj.pcapacitacao.service;

import static br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum.MSG042;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import br.gov.rj.pcapacitacao.model.entity.*;
import br.gov.rj.pcapacitacao.model.mapper.AulaLinksVideosExternosMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaConteudoReqDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaConteudoRespDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaReqDto;
import br.gov.rj.pcapacitacao.model.dto.aula.AulaRespDto;
import br.gov.rj.pcapacitacao.model.enums.ModalidadeCursoEnum;
import br.gov.rj.pcapacitacao.model.enums.TipoConteudoAulaEnum;
import br.gov.rj.pcapacitacao.model.mapper.AulaConteudoMapper;
import br.gov.rj.pcapacitacao.model.mapper.AulaMapper;
import br.gov.rj.pcapacitacao.repository.AulaConteudoRepository;
import br.gov.rj.pcapacitacao.repository.AulaRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.util.StringUtils;

@Service
@AllArgsConstructor
@Data
public class AulaService {

    private final AulaConteudoRepository aulaConteudoRepository;
    private AulaMapper mapper;
    private AulaConteudoMapper aulaConteudoMapper;
    private AulaLinksVideosExternosMapper aulaLinksVideosExternosMapper;
    private AulaRepository repository;
    private ArquivoService arquivoService;
    private ModuloRepository moduloRepository;

    private static final Logger logger = LoggerFactory.getLogger(AulaService.class);

    @Transactional(rollbackFor = Exception.class)
    public AulaRespDto incluir(@Valid AulaReqDto request) throws ApplicationException {
        //precaução para envio deste campo ao salvar
        request.setId(null);

        ModuloEntity moduloEntity = moduloRepository.findById(request.getIdModulo())
                .orElseThrow(RecursoNaoEncontradoException::new);
        validarCamposTemporais(request, moduloEntity.getCurso().getModalidade());
        if (request.getOrdenacao() == null || request.getOrdenacao() < 1) {
            request.setOrdenacao(ultimaOrdemPorModulo(request.getIdModulo()) + 1);
        }

        AulaEntity entity = mapper.toEntity(request);
        entity.setModulo(moduloEntity);

        associarConteudosAula(request, entity);
        associarLinksAula(request, entity);

        AulaEntity saved = repository.save(entity);
        realizarOrdenacaoInclusao(saved);

        return mapper.toDto(saved);
    }

    @Transactional(rollbackFor = Exception.class)
    protected void associarLinksAula(AulaReqDto request, AulaEntity aulaEntity) {
        List<AulaLinksVideosExternosEntity> linksVideosExterno = request.getLinksVideosExterno().stream()
                .map(linkDto -> {
                    AulaLinksVideosExternosEntity link = aulaLinksVideosExternosMapper.toEntity(linkDto);
                    link.setAula(aulaEntity); // Associa
                    return link;
                })
                .collect(Collectors.toList());
        aulaEntity.setLinksVideosExterno(linksVideosExterno);
    }

    @Transactional()
    public void realizarOrdenacao(AulaEntity entity) {
        realizarOrdenacao(entity, false);
    }

    @Transactional()
    public void realizarOrdenacaoInclusao(AulaEntity entity) {
        realizarOrdenacao(entity, true);
    }

    private void realizarOrdenacao(AulaEntity entity, boolean posicionarAposEmpates) {
        List<AulaEntity> aulas = repository.findAllByModuloIdOrderByOrdenacaoAsc(entity.getModulo().getId());
        aulas.sort(Comparator
                .comparing(AulaEntity::getOrdenacao)
                .thenComparing(AulaEntity::getId));

        AulaEntity aulaCorrente = null;
        for (AulaEntity aula : aulas) {
            if (entity.getId().equals(aula.getId())) {
                aulaCorrente = aula;
                break;
            }
        }

        if (aulaCorrente == null) {
            return;
        }

        aulas.remove(aulaCorrente);

        int novoIndice;
        if (posicionarAposEmpates) {
            novoIndice = 0;
            while (novoIndice < aulas.size()
                    && aulas.get(novoIndice).getOrdenacao() <= entity.getOrdenacao()) {
                novoIndice++;
            }
        } else {
            novoIndice = Math.max(0, entity.getOrdenacao() - 1);
            if (novoIndice > aulas.size()) {
                novoIndice = aulas.size();
            }
        }

        aulas.add(novoIndice, aulaCorrente);
        reordenar(aulas);
    }

    @Transactional()
    public void reordenar(Long idModulo) {
        List<AulaEntity> aulas = repository.findAllByModuloIdOrderByOrdenacaoAsc(idModulo);
        aulas.sort(Comparator
                .comparing(AulaEntity::getOrdenacao)
                .thenComparing(AulaEntity::getId));
        reordenar(aulas);
    }

    private void reordenar(List<AulaEntity> aulas) {
        int ordem = 1;
        for (AulaEntity aula : aulas) {
            aula.setOrdenacao(ordem++);
        }
        repository.saveAll(aulas);
    }

    @Transactional(rollbackFor = Exception.class)
    protected void associarConteudosAula(@Valid AulaReqDto request, AulaEntity aula) throws ApplicationException {
        List<Long> arquivosConfirmar = new ArrayList<>();

        HashMap<Long, ArquivoEntity> arquivos = new HashMap<>();
        arquivoService.obterArquivosEntidade(
                request.getConteudos().stream()
                        .map(item -> item.getArquivo().getId())
                        .collect(Collectors.toList()
                        )).forEach(item -> arquivos.put(item.getId(), item));


        List<AulaConteudoEntity> conteudos = request.getConteudos().stream()
                .map(conteudoDto -> {
                            AulaConteudoEntity conteudo = aulaConteudoMapper.toEntity(conteudoDto);
                            conteudo.setArquivo(arquivos.get(conteudoDto.getArquivo().getId()));
                            conteudo.setAula(aula);
                            return conteudo;
                        }
                ).collect(Collectors.toList());


        arquivoService.confirmaArquivoUpload(arquivosConfirmar);
        aula.setConteudos(conteudos);
    }

    private void validarCamposTemporais(@Valid AulaReqDto request, ModalidadeCursoEnum modalidadeCurso) throws NegocioException {
        boolean deveExigirCamposTemporais = modalidadeCurso == null || !ModalidadeCursoEnum.ONLINE.equals(modalidadeCurso);

        if (!deveExigirCamposTemporais) {
            return;
        }

        if (request.getDataInicio() == null) {
            throw new NegocioException(MessageKeyEnum.MSG301);
        }

        if (!StringUtils.hasText(request.getHorarioInicio())) {
            throw new NegocioException(MessageKeyEnum.MSG301);
        }

        if (!StringUtils.hasText(request.getHorarioFim())) {
            throw new NegocioException(MessageKeyEnum.MSG301);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public AulaRespDto alterar(Long id, @Valid AulaReqDto request) throws ApplicationException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (!id.equals(request.getId())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        AulaEntity entity = repository.findById(request.getId())
                .orElseThrow(RecursoNaoEncontradoException::new);
        ModuloEntity moduloEntity = moduloRepository.findById(request.getIdModulo())
                .orElseThrow(RecursoNaoEncontradoException::new);
        validarCamposTemporais(request, moduloEntity.getCurso().getModalidade());
        boolean ordemAlterada = request.getOrdenacao().compareTo(entity.getOrdenacao()) != 0;

        mapper.updateEntityFromDto(entity, request);

        atualizaRelacaoLinksAula(request, entity);
        atualizaRelacaoConteudosModulo(entity, request.getConteudos());

        AulaEntity response = repository.save(entity);
        if (ordemAlterada) {
            realizarOrdenacao(response);
        }

        return mapper.toDto(response);
    }

    private void atualizaRelacaoLinksAula(AulaReqDto request, AulaEntity entity) {
        entity.getLinksVideosExterno().clear();

        if (request.getLinksVideosExterno() != null) {
            List<AulaLinksVideosExternosEntity> linksVideosExterno = request.getLinksVideosExterno().stream()
                    .map(linkDto -> {
                        AulaLinksVideosExternosEntity link = aulaLinksVideosExternosMapper.toEntity(linkDto);
                        link.setAula(entity); // Associa
                        return link;
                    })
                    .collect(Collectors.toList());
            entity.getLinksVideosExterno().addAll(linksVideosExterno);
        }
    }

    private void atualizaRelacaoConteudosModulo(AulaEntity entity,
                                                List<AulaConteudoReqDto> conteudosAtualizar)
            throws ApplicationException {

        // Mapa dos conteúdos existentes
        Map<Long, AulaConteudoEntity> conteudosExistentes = entity.getConteudos().stream()
                .filter(c -> c.getId() != null)
                .collect(Collectors.toMap(AulaConteudoEntity::getId, c -> c));

        List<AulaConteudoEntity> conteudosAtualizados = new ArrayList<>();

        if (conteudosAtualizar != null) {

            for (AulaConteudoReqDto dto : conteudosAtualizar) {

                AulaConteudoEntity conteudo =
                        dto.getId() != null && conteudosExistentes.containsKey(dto.getId())
                                ? conteudosExistentes.get(dto.getId())
                                : aulaConteudoMapper.toEntity(dto);

                // Capture o arquivo ANTES de atualizar o conteúdo
                Long idArquivoAntigo = conteudo.getArquivo() != null
                        ? conteudo.getArquivo().getId()
                        : null;

                // Atualiza entidade com os novos valores
                aulaConteudoMapper.updateEntityFromDto(conteudo, dto);
                conteudo.setAula(entity);

                Long idArquivoNovo = dto.getArquivo().getId();

                // Verifica troca de arquivo
                if (!Objects.equals(idArquivoAntigo, idArquivoNovo)) {

                    // confirma upload do novo arquivo
                    try {
                        arquivoService.confirmaArquivoUpload(idArquivoNovo);
                    } catch (Exception e) {
                        throw new NegocioException(MSG042);
                    }

                    // exclui o antigo se existir
                    if (idArquivoAntigo != null) {
                        arquivoService.excluirArquivo(idArquivoAntigo);
                    }
                }

                conteudosAtualizados.add(conteudo);
            }
        }

        // --- Remover arquivos que não são mais usados ---
        List<Long> idsNovos = conteudosAtualizados.stream()
                .map(c -> c.getArquivo().getId())
                .collect(Collectors.toSet())
                .stream().toList();

        List<Long> idsAntigos = entity.getConteudos().stream()
                .map(c -> c.getArquivo().getId())
                .toList();

        List<Long> idsRemovidos = idsAntigos.stream()
                .filter(id -> !idsNovos.contains(id))
                .toList();

        if (!idsRemovidos.isEmpty()) {
            arquivoService.remover(idsRemovidos);
        }

        // --- Atualiza relação final ---
        entity.getConteudos().clear();
        entity.getConteudos().addAll(conteudosAtualizados);
    }

    public AulaRespDto obter(Long id) throws RecursoNaoEncontradoException {
        AulaEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        AulaRespDto dto = mapper.toDto(entity);
        return dto;
    }

    public AulaRespDto obterAulaItem(Long id) throws RecursoNaoEncontradoException {
        List<Object[]> obj = repository.findAsItem(id);

        if (obj == null) {
            throw new RecursoNaoEncontradoException();
        }

        AulaRespDto dto = new AulaRespDto();

        for (Object[] item : obj) {
            dto.setTitulo((String) item[1]);
            dto.setDescricao((String) item[2]);
        }

        dto.setId(id);

        List<Object[]> objs = aulaConteudoRepository.findItensByAula(id);

        dto.setConteudos(new ArrayList<>());
        AulaConteudoRespDto arq;
        ArquivoRespDto arquivo;

        for (Object[] item : objs) {
            arq = new AulaConteudoRespDto();
            arq.setId((Long) item[0]);
            arq.setTipoConteudoAula((TipoConteudoAulaEnum) item[2]);
            arquivo = new ArquivoRespDto();
            arquivo.setId((Long) item[3]);
            arquivo.setNome((String) item[4]);
            arq.setArquivo(arquivo);

            dto.getConteudos().add(arq);
        }

        return dto;
    }

    private Long getDuracao(String horarioInicio, String horarioFim) {
        if (horarioInicio == null || horarioFim == null) {
            return null;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime inicio = LocalTime.parse(horarioInicio, formatter);
        LocalTime fim = LocalTime.parse(horarioFim, formatter);

        return Duration.between(inicio, fim).toMinutes();
    }

    @Transactional(rollbackFor = Exception.class)
    public void deletar(Long id) throws RecursoNaoEncontradoException {
        AulaEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        repository.delete(entity);
        reordenar(entity.getModulo().getId());
    }

    public PageableRespDto<AulaRespDto> obterAulasModulo(Long idModulo, AulaFiltroDto filtro) throws RecursoNaoEncontradoException {
        moduloRepository.findById(idModulo).orElseThrow(RecursoNaoEncontradoException::new);
        Page<AulaEntity> modulos = repository.findAllByModuloIdOrderByOrdenacaoAsc(idModulo, getPageable(filtro.getPageNumber(), filtro.getPageSize()));
        List<AulaRespDto> moduloResp = mapper.toDto(modulos.getContent());

        PageableRespDto<AulaRespDto> response = PaginacaoUtils.toPageMap(DynamicParameters.get(), (int) modulos.getTotalElements(),
                filtro.getPageNumber(), modulos.getSize());

        response.setContent(moduloResp);

        return response;
    }

    public Integer ultimaOrdemPorModulo(Long idModulo) {
        return repository.maxOrdemByModuloId(idModulo).orElse(0);
    }

    private static PageRequest getPageable(Integer pageNumber, Integer pageSize) {
        if (pageNumber == null) {
            pageNumber = 0;
        }

        if (pageSize == null) {
            pageSize = 0;
        }

        if (pageNumber >= 1) {
            pageNumber = pageNumber - 1;
        }

        return PageRequest.of(pageNumber, pageSize);
    }
}

package br.gov.rj.pcapacitacao.service;

import static br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum.MSG042;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import br.gov.rj.pcapacitacao.model.entity.*;
import br.gov.rj.pcapacitacao.model.mapper.*;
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
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloConteudoReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloItemRespDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloReqDto;
import br.gov.rj.pcapacitacao.model.dto.modulo.ModuloRespDto;
import br.gov.rj.pcapacitacao.repository.AvaliacaoRepository;
import br.gov.rj.pcapacitacao.repository.CursoRepository;
import br.gov.rj.pcapacitacao.repository.InscricaoCursoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloLinksConteudoRepository;
import br.gov.rj.pcapacitacao.repository.ModuloLinksMaterialApoioRepository;
import br.gov.rj.pcapacitacao.repository.ModuloRepository;
import br.gov.rj.pcapacitacao.repository.TurmaRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class ModuloService {

    private ModuloRepository repository;
    private CursoRepository cursoRepository;
    private CursoService cursoService;
    private final TurmaRepository turmaRepository;
    private final InscricaoCursoRepository inscricaoCursoRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    private ModuloMapper mapper;
    private ModuloLinksConteudoMapper moduloLinksConteudoMapper;
    private ModuloLinksVideosExternosMapper moduloLinksVideosExternosMapper;
    private ModuloLinksMaterialApoioMapper moduloLinksMaterialApoioMapper;
    private ModuloConteudoMapper moduloConteudoMapper;

    private ModuloLinksConteudoRepository moduloLinksConteudoRepository;
    private ModuloLinksMaterialApoioRepository moduloLinksMaterialApoioRepository;

    private ArquivoService arquivoService;

    private static final Logger logger = LoggerFactory.getLogger(ModuloService.class);

    @Transactional()
    public void realizarOrdenacao(ModuloEntity entity) {
        realizarOrdenacao(entity, false);
    }

    @Transactional()
    public void realizarOrdenacaoInclusao(ModuloEntity entity) {
        realizarOrdenacao(entity, true);
    }

    private void realizarOrdenacao(ModuloEntity entity, boolean posicionarAposEmpates) {
        List<ModuloEntity> modulos = repository.findAllByCursoIdOrderByOrdenacaoAsc(entity.getCurso().getId());
        modulos.sort(Comparator
                .comparing(ModuloEntity::getOrdenacao)
                .thenComparing(ModuloEntity::getId));

        ModuloEntity moduloCorrente = null;
        for (ModuloEntity modulo : modulos) {
            if (entity.getId().equals(modulo.getId())) {
                moduloCorrente = modulo;
                break;
            }
        }

        if (moduloCorrente == null) {
            return;
        }

        modulos.remove(moduloCorrente);

        int novoIndice;
        if (posicionarAposEmpates) {
            novoIndice = 0;
            while (novoIndice < modulos.size()
                    && modulos.get(novoIndice).getOrdenacao() <= entity.getOrdenacao()) {
                novoIndice++;
            }
        } else {
            novoIndice = Math.max(0, entity.getOrdenacao() - 1);
            if (novoIndice > modulos.size()) {
                novoIndice = modulos.size();
            }
        }

        modulos.add(novoIndice, moduloCorrente);
        reordenar(modulos);
    }

    @Transactional()
    public void reordenar(Long idCurso) {
        List<ModuloEntity> modulos = repository.findAllByCursoIdOrderByOrdenacaoAsc(idCurso);
        modulos.sort(Comparator
                .comparing(ModuloEntity::getOrdenacao)
                .thenComparing(ModuloEntity::getId));
        reordenar(modulos);
    }

    private void reordenar(List<ModuloEntity> modulos) {
        int ordem = 1;
        for (ModuloEntity modulo : modulos) {
            modulo.setOrdenacao(ordem++);
        }
        repository.saveAll(modulos);
    }

    @Transactional(rollbackFor = Exception.class)
    public ModuloRespDto incluir(@Valid ModuloReqDto request) throws ApplicationException {
        //precaução para envio deste campo ao salvar
        request.setId(null);
        validacoesRequestModulo(request, null);

        CursoEntity cursoEntity = cursoRepository.findById(request.getIdCurso())
                .orElseThrow(RecursoNaoEncontradoException::new);

        ModuloEntity entity = mapper.toEntity(request);
        entity.setCurso(cursoEntity);

        associarLinksModulo(request, entity);
        associarConteudosModulo(request, entity);

        ModuloEntity saved = repository.save(entity);
        realizarOrdenacaoInclusao(saved);
        return mapper.toDto(saved);
    }

    private void validacoesRequestModulo(@Valid ModuloReqDto request, Long idModulo) throws NegocioException {
        if (!Boolean.TRUE.equals(request.getPublicado())) {
            return;
        }

        if (idModulo == null || !avaliacaoRepository.existsByModuloIdAndPublicadoTrue(idModulo)) {
            throw new NegocioException(MessageKeyEnum.MSG065);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    protected void associarConteudosModulo(@Valid ModuloReqDto request, ModuloEntity modulo) throws ApplicationException {
        List<Long> arquivosConfirmar = new ArrayList<>();

        HashMap<Long, ArquivoEntity> arquivos = new HashMap<>();
        arquivoService.obterArquivosEntidade(
                request.getConteudos().stream()
                        .map(item -> item.getArquivo().getId())
                        .collect(Collectors.toList()
                        )).forEach(item -> arquivos.put(item.getId(), item));


        List<ModuloConteudoEntity> conteudos = request.getConteudos().stream()
                .map(conteudoDto -> {
                            ModuloConteudoEntity conteudo = moduloConteudoMapper.toEntity(conteudoDto);
                            conteudo.setArquivo(arquivos.get(conteudoDto.getArquivo().getId()));
                            conteudo.setModulo(modulo);
                            return conteudo;
                        }
                ).collect(Collectors.toList());


        arquivoService.confirmaArquivoUpload(arquivosConfirmar);
        modulo.setConteudos(conteudos);
    }

    @Transactional(rollbackFor = Exception.class)
    protected void associarLinksModulo(ModuloReqDto request, ModuloEntity modulo) {

        List<ModuloLinksVideosExternosEntity> linksVideosExterno = request.getLinksVideosExterno().stream()
                .map(linkDto -> {
                    ModuloLinksVideosExternosEntity link = moduloLinksVideosExternosMapper.toEntity(linkDto);
                    link.setModulo(modulo); // Associa
                    return link;
                })
                .collect(Collectors.toList());
        modulo.setLinksVideosExterno(linksVideosExterno);

        List<ModuloLinksConteudoEntity> linksConteudo = request.getLinksConteudo().stream()
                .map(linkDto -> {
                    ModuloLinksConteudoEntity link = moduloLinksConteudoMapper.toEntity(linkDto);
                    link.setModulo(modulo); // Associa
                    return link;
                })
                .collect(Collectors.toList());
        modulo.setLinksConteudo(linksConteudo);

        List<ModuloLinksMaterialApoioEntity> linksMaterialApoio = request.getLinksMaterialApoio().stream()
                .map(linkDto -> {
                    ModuloLinksMaterialApoioEntity link = moduloLinksMaterialApoioMapper.toEntity(linkDto);
                    link.setModulo(modulo); // Associa
                    return link;
                })
                .collect(Collectors.toList());
        modulo.setLinksMaterialApoio(linksMaterialApoio);
    }

    @Transactional(rollbackFor = Exception.class)
    public ModuloRespDto alterar(Long id, @Valid ModuloReqDto request) throws ApplicationException {

        if (request.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (!id.equals(request.getId())) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        validacoesRequestModulo(request, id);

        ModuloEntity entity = repository.findById(request.getId())
                .orElseThrow(RecursoNaoEncontradoException::new);
        boolean ordemAlterada = request.getOrdenacao().compareTo(entity.getOrdenacao()) != 0;


        mapper.updateEntityFromDto(entity, request);

        atualizaRelacaoLinksModulo(request, entity);
        atualizaRelacaoConteudosModulo(entity, request.getConteudos());

        ModuloEntity response = repository.save(entity);

        if (ordemAlterada) {
            realizarOrdenacao(entity);
        }

        return mapper.toDto(response);
    }

    private void atualizaRelacaoConteudosModulo(ModuloEntity entity,
                                                List<ModuloConteudoReqDto> conteudosAtualizar)
            throws ApplicationException {

        // Mapa dos conteúdos existentes
        Map<Long, ModuloConteudoEntity> conteudosExistentes = entity.getConteudos().stream()
                .filter(c -> c.getId() != null)
                .collect(Collectors.toMap(ModuloConteudoEntity::getId, c -> c));

        List<ModuloConteudoEntity> conteudosAtualizados = new ArrayList<>();

        if(conteudosAtualizar != null) {
            for (ModuloConteudoReqDto dto : conteudosAtualizar) {

                ModuloConteudoEntity conteudo =
                        dto.getId() != null && conteudosExistentes.containsKey(dto.getId())
                                ? conteudosExistentes.get(dto.getId())
                                : moduloConteudoMapper.toEntity(dto);

                // Capture o arquivo ANTES de atualizar o conteúdo
                Long idArquivoAntigo = conteudo.getArquivo() != null
                        ? conteudo.getArquivo().getId()
                        : null;

                // Atualiza entidade com os novos valores
                moduloConteudoMapper.updateEntityFromDto(conteudo, dto);
                conteudo.setModulo(entity);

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


    private void atualizaRelacaoLinksModulo(ModuloReqDto request, ModuloEntity entity) {
        entity.getLinksConteudo().clear();
        entity.getLinksMaterialApoio().clear();
        entity.getLinksVideosExterno().clear();

        if (request.getLinksVideosExterno() != null) {
            List<ModuloLinksVideosExternosEntity> linksVideosExterno = request.getLinksVideosExterno().stream()
                    .map(linkDto -> {
                        ModuloLinksVideosExternosEntity link = moduloLinksVideosExternosMapper.toEntity(linkDto);
                        link.setModulo(entity); // Associa
                        return link;
                    })
                    .collect(Collectors.toList());
            entity.getLinksVideosExterno().addAll(linksVideosExterno);
        }

        if (request.getLinksConteudo() != null) {
            List<ModuloLinksConteudoEntity> novosLinks = request.getLinksConteudo().stream()
                    .map(linkDto -> {
                        ModuloLinksConteudoEntity link = moduloLinksConteudoMapper.toEntity(linkDto);
                        link.setModulo(entity);
                        return link;
                    })
                    .toList();

            entity.getLinksConteudo().addAll(novosLinks);
        }

        if (request.getLinksMaterialApoio() != null) {
            List<ModuloLinksMaterialApoioEntity> novosLinks = request.getLinksMaterialApoio().stream()
                    .map(linkDto -> {
                        ModuloLinksMaterialApoioEntity link = moduloLinksMaterialApoioMapper.toEntity(linkDto);
                        link.setModulo(entity);
                        return link;
                    })
                    .toList();

            entity.getLinksMaterialApoio().addAll(novosLinks);
        }
    }

    public ModuloRespDto obter(Long id) throws RecursoNaoEncontradoException {
        ModuloEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toDto(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deletar(Long id) throws RecursoNaoEncontradoException, NegocioException {
        ModuloEntity entity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        cursoService.validaCursoContemAlunosInscritos(entity.getCurso().getId(), MessageKeyEnum.MSG212);
        repository.delete(entity);
        reordenar(entity.getCurso().getId());
    }

    public PageableRespDto<ModuloRespDto> obterModulosCursos(Long idCurso, ModuloFiltroDto filtro) throws RecursoNaoEncontradoException {
        cursoRepository.findById(idCurso).orElseThrow(RecursoNaoEncontradoException::new);
        Page<ModuloEntity> modulos = repository.findAllByCursoIdOrderByOrdenacaoAsc(idCurso, getPageable(filtro.getPageNumber(), filtro.getPageSize()));
        List<ModuloRespDto> moduloResp = mapper.toDto(modulos.getContent());

        PageableRespDto<ModuloRespDto> response = PaginacaoUtils.toPageMap(DynamicParameters.get(), (int) modulos.getTotalElements(),
                filtro.getPageNumber(), modulos.getSize());

        response.setContent(moduloResp);

        return response;
    }

    public List<ModuloItemRespDto> obterModulosCurso(Long idCurso) {
        DynamicParameters parameters = DynamicParameters.get();
        parameters.append("curso", idCurso);
        return mapper.toModuloCursoItem(repository.findNative("modulos-curso-list", parameters));
    }

    private static PageRequest getPageable(Integer pageNumber, Integer pageSize) {
        if(pageNumber == null){
            pageNumber = 0;
        }

        if(pageSize == null){
            pageSize = 0;
        }

        if(pageNumber >= 1){
            pageNumber = pageNumber - 1;
        }

        return PageRequest.of(pageNumber, pageSize);
    }
}

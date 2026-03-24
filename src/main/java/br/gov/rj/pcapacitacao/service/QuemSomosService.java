package br.gov.rj.pcapacitacao.service;

import static br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum.MSG042;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.NegocioException;
import br.gov.rj.pcapacitacao.exception.RecursoNaoEncontradoException;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoReqDto;
import br.gov.rj.pcapacitacao.model.dto.arquivo.ArquivoRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.BlocoQuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.BlocoQuemSomosRespDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosFiltroDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosReqDto;
import br.gov.rj.pcapacitacao.model.dto.quemsomos.QuemSomosRespDto;
import br.gov.rj.pcapacitacao.model.entity.ArquivoEntity;
import br.gov.rj.pcapacitacao.model.entity.BlocoQuemSomosEntity;
import br.gov.rj.pcapacitacao.model.entity.QuemSomosEntity;
import br.gov.rj.pcapacitacao.model.mapper.BlocoQuemSomosMapper;
import br.gov.rj.pcapacitacao.model.mapper.QuemSomosMapper;
import br.gov.rj.pcapacitacao.repository.BlocoQuemSomosRepository;
import br.gov.rj.pcapacitacao.repository.QuemSomosRepository;
import br.gov.rj.pcapacitacao.service.utils.PaginacaoUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

@Service
@AllArgsConstructor
@Data
public class QuemSomosService {

    private final QuemSomosRepository repository;
    private final BlocoQuemSomosRepository blocoQuemSomosRepository;
    private final QuemSomosMapper mapper;
    private final BlocoQuemSomosMapper blocoQuemSomosMapper;
    private final ArquivoService arquivoService;

    private static final Logger logger = LoggerFactory.getLogger(QuemSomosService.class);

    @Cacheable(cacheNames = "quem-somos")
    public List<QuemSomosRespDto> listarPublico() throws ApplicationException {
        List<QuemSomosRespDto> itens = mapper.toQuemSomosList(repository.findNative("quemsomos-publicado-list", DynamicParameters.get()));

        DynamicParameters parameters;
        List<BlocoQuemSomosRespDto> blocos;
        List<ArquivoRespDto> arquivos;

        for (QuemSomosRespDto quemsomos : itens) {
            parameters = DynamicParameters.get();
            parameters.append("quemsomos", quemsomos.getId());
            blocos = mapper.toQuemSomosBlocoList(repository.findNative("quemsomos-bloco-list", parameters));

            for (BlocoQuemSomosRespDto bloco : blocos) {
                parameters = DynamicParameters.get();
                parameters.append("bloco", bloco.getId());
                arquivos = mapper.toQuemSomosArquivoList(repository.findNative("quemsomos-arquivo-list", parameters));
                bloco.setArquivos(arquivos);
            }

            quemsomos.setBlocos(blocos);
        }

        return itens;
    }

    @Cacheable(cacheNames = "quem-somos", key = "#filtro")
    public PageableRespDto<QuemSomosDto> pesquisar(QuemSomosFiltroDto filtro) {

        DynamicParameters parameters = DynamicParameters.get();
        parameters.appendLike("titulo", filtro.getTitulo() != null ? filtro.getTitulo().toUpperCase() : null);
        parameters.appendLike("descricao", filtro.getDescricao() != null ? filtro.getDescricao().toUpperCase() : null);
        if (Objects.nonNull(filtro.getPublicado())) {
            parameters.appendSimNao("publicado", filtro.getPublicado());
        }

        Integer count = mapper
                .toInteger(repository.findOneNative("quemsomos-paginado-count", parameters));

        PageableRespDto<QuemSomosDto> pageMap = PaginacaoUtils.toPageMap(parameters, count, filtro.getPageNumber(), filtro.getPageSize());

        List<QuemSomosDto> itens = mapper
                .toMapNativeQuemSomos(repository.findNative("quemsomos-paginado", parameters));

        pageMap.setContent(itens);
        return pageMap;
    }

    @Cacheable(cacheNames = "quem-somos", key = "#id")
    public QuemSomosRespDto obter(Long id) throws RecursoNaoEncontradoException {
        QuemSomosEntity quemSomosEntity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        return mapper.toQuemSomosRespDto(quemSomosEntity);
    }

    @CacheEvict(cacheNames = "quem-somos", allEntries = true)
    public void deletar(Long id) throws RecursoNaoEncontradoException {
        QuemSomosEntity quemSomosEntity = repository.findById(id).orElseThrow(RecursoNaoEncontradoException::new);
        repository.delete(quemSomosEntity);
        reordenar();
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "quem-somos", allEntries = true)
    public QuemSomosRespDto salvar(QuemSomosReqDto dto) throws NegocioException {
        //precaução para envio deste campo ao salvar
        dto.setId(null);

        validarTituloExistente(dto);

        // Converte DTO principal para entidade
        QuemSomosEntity entity = mapper.toEntitySemBlocos(dto); // sem os blocos inicialmente
        List<BlocoQuemSomosEntity> blocos = new ArrayList<>();

        // Mapeia e adiciona os blocos com arquivos
        for (BlocoQuemSomosReqDto blocoReqDto : dto.getBlocos()) {
            BlocoQuemSomosEntity bloco = mapper.toEntity(blocoReqDto);
            bloco.setQuemSomos(entity); // vincula o quemSomos pai

            // Mapeia arquivos para o bloco
            List<ArquivoEntity> arquivos = new ArrayList<>();
            for (ArquivoReqDto arquivoReqDto : blocoReqDto.getArquivos()) {

                try {//confirma o arquivo temporário
                    ArquivoEntity arquivoConfirmado = arquivoService.confirmaArquivoUpload(arquivoReqDto.getId());
                    arquivos.add(arquivoConfirmado);
                } catch (Exception e) {
                    throw new NegocioException(MSG042);
                }
            }

            bloco.setArquivos(arquivos);
            blocos.add(bloco);
        }
        entity.setBlocos(blocos);

            entity.setOrdenacao(dto.getOrdenacao());

        // Salva a entidade principal com os blocos e arquivos (via tabela intermediária)
        QuemSomosEntity saved = repository.save(entity);

        List<QuemSomosEntity> itens = repository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
        realizarOrdenacao(entity, itens);

        return mapper.toQuemSomosRespDto(saved);
    }

    private void validarTituloExistente(QuemSomosReqDto dto) throws NegocioException {
        Optional<QuemSomosEntity> firstByTituloEqualsIgnoreCase = repository.findFirstByTituloEqualsIgnoreCase(dto.getTitulo());
        if (firstByTituloEqualsIgnoreCase.isPresent()) {
            throw new NegocioException(MessageKeyEnum.MSG044);
        }
    }

    @Cacheable(cacheNames = "quem-somos")
    public List<QuemSomosRespDto> listar() {
        List<QuemSomosEntity> quemSomosPublicados = repository.findAllByPublicadoOrderByOrdenacaoAsc(Boolean.TRUE);
        return mapper.toQuemSomosRespDto(quemSomosPublicados);
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "quem-somos", allEntries = true)
    public QuemSomosRespDto alterar(Long id, @Valid QuemSomosReqDto quemSomosReqDto) throws RecursoNaoEncontradoException, NegocioException {
        if (quemSomosReqDto.getId() == null) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO);
        }

        if (id.compareTo(quemSomosReqDto.getId()) != 0) {
            throw new NegocioException(MessageKeyEnum.ID_INVALIDO_URL);
        }

        QuemSomosEntity quemSomosEntity = repository.findById(quemSomosReqDto.getId()).orElseThrow(RecursoNaoEncontradoException::new);
        boolean ordemAlterada = quemSomosReqDto.getOrdenacao().compareTo(quemSomosEntity.getOrdenacao()) != 0;

        validarTituloExistenteAlterarQuemSomos(quemSomosReqDto, quemSomosEntity);

        mapper.updateEntitySemBlocosFromDto(quemSomosReqDto, quemSomosEntity);

        sincronizarBlocos(quemSomosEntity, quemSomosReqDto.getBlocos());

        QuemSomosEntity saved = repository.save(quemSomosEntity);

        if (ordemAlterada) {
            List<QuemSomosEntity> itens = repository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
            realizarOrdenacao(saved, itens);
        }

        return mapper.toQuemSomosRespDto(saved);
    }

    private void validarTituloExistenteAlterarQuemSomos(@Valid QuemSomosReqDto quemSomosReqDto, QuemSomosEntity quemSomosEntity) throws NegocioException {
        if (!quemSomosReqDto.getTitulo().equalsIgnoreCase(quemSomosEntity.getTitulo())) {
            Optional<QuemSomosEntity> firstByTituloEqualsIgnoreCaseAndIdNotIn = repository.findFirstByTituloEqualsIgnoreCaseAndIdNotIn(quemSomosReqDto.getTitulo(),
                    Collections.singletonList(quemSomosEntity.getId()));

            if (firstByTituloEqualsIgnoreCaseAndIdNotIn.isPresent()) {
                throw new NegocioException(MessageKeyEnum.MSG044);
            }
        }
    }

    private void sincronizarBlocos(QuemSomosEntity quemSomosEntity, List<BlocoQuemSomosReqDto> blocosAtualizar) throws NegocioException {
        Map<Long, BlocoQuemSomosEntity> blocosExistentes = quemSomosEntity.getBlocos().stream()
                .collect(Collectors.toMap(BlocoQuemSomosEntity::getId, b -> b));

        List<BlocoQuemSomosEntity> blocosAtualizados = new ArrayList<>();

        for (BlocoQuemSomosReqDto blocoDto : blocosAtualizar) {
            BlocoQuemSomosEntity bloco;

            //verifica se o bloco existe
            if (blocoDto.getId() != null && blocosExistentes.containsKey(blocoDto.getId())) {
                bloco = blocosExistentes.get(blocoDto.getId());
                blocoQuemSomosMapper.updateBlocoFromDto(blocoDto, bloco);

            } else { //novo bloco
                bloco = mapper.toEntity(blocoDto);
                bloco.setQuemSomos(quemSomosEntity);
            }

            //Sincroniza os arquivos
            if (bloco.getId() == null) {
                sincronizaArquivosParaBlocoNovo(bloco); // bloco novo
            } else {
                sincronizarArquivos(bloco, blocoDto.getArquivos()); // bloco já existente
            }

            blocosAtualizados.add(bloco);
        }

        quemSomosEntity.getBlocos().clear();
        quemSomosEntity.getBlocos().addAll(blocosAtualizados);
    }

    private void sincronizarArquivos(BlocoQuemSomosEntity bloco, List<ArquivoReqDto> arquivosDto) throws NegocioException {

        Map<Long, ArquivoEntity> arquivosExistentes = bloco.getArquivos().stream()
                .collect(Collectors.toMap(ArquivoEntity::getId, a -> a));

        List<ArquivoEntity> arquivosAtualizados = new ArrayList<>();
        Set<Long> idsMantidos = new HashSet<>();

        for (ArquivoReqDto arquivoDto : arquivosDto) {
            ArquivoEntity arquivo;

            if (arquivoDto.getId() != null && arquivosExistentes.containsKey(arquivoDto.getId())) {
                // Arquivo já existente → mantém
                arquivo = arquivosExistentes.get(arquivoDto.getId());
                idsMantidos.add(arquivo.getId());
            } else {
                // Novo arquivo → confirma upload
                try {
                    arquivo = arquivoService.confirmaArquivoUpload(arquivoDto.getId());
                    idsMantidos.add(arquivo.getId());
                } catch (Exception e) {
                    throw new NegocioException(MSG042);
                }
            }

            arquivosAtualizados.add(arquivo);
        }

        //Remover arquivos que não foram mantidos
        for (ArquivoEntity arquivoAntigo : bloco.getArquivos()) {
            if (!idsMantidos.contains(arquivoAntigo.getId())) {
                try {
                    arquivoService.excluirArquivo(arquivoAntigo.getId());
                } catch (Exception e) {
                    // Loga o erro mas não interrompe a transação principal
                    logger.warn("Falha ao excluir arquivo de ID={} do bloco ID={}", arquivoAntigo.getId(), bloco.getId(), e);
                }
            }
        }

        bloco.getArquivos().clear();
        bloco.getArquivos().addAll(arquivosAtualizados);
    }

    private void sincronizaArquivosParaBlocoNovo(BlocoQuemSomosEntity bloco) {
        List<Long> idsArquivos = bloco.getArquivos().stream().map(ArquivoEntity::getId).toList();
        List<ArquivoEntity> arquivosConfirmados = arquivoService.confirmaArquivoUpload(idsArquivos);
        bloco.getArquivos().clear();
        bloco.setArquivos(arquivosConfirmados);
    }

    @Transactional
    public void reordenar() {
        List<QuemSomosEntity> itens = repository.findAll(Sort.by(Sort.Direction.ASC, "ordenacao"));
        int ordem = 1;
        for (QuemSomosEntity item : itens) {
            item.setOrdenacao(ordem++);
        }
        repository.saveAll(itens);
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public List<QuemSomosEntity> realizarOrdenacao(QuemSomosEntity corrente, List<QuemSomosEntity> itens) {
        // 1. Criar uma cópia para evitar efeitos colaterais na lista original
        List<QuemSomosEntity> lista = new ArrayList<>(itens);

        // 2. Encontrar o índice atual do elemento com o ID especificado
        int indiceAtual = -1;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == corrente.getId()) {
                indiceAtual = i;
                break;
            }
        }

        // Se o ID não for encontrado, retorna a lista como está
        if (indiceAtual == -1) return lista;

        // 3. Remover o item da posição atual
        QuemSomosEntity itemMovido = lista.remove(indiceAtual);

        // 4. Calcular o novo índice (ordem 1 = índice 0) com proteção de limites
        int novoIndice = corrente.getOrdenacao().intValue() - 1;
        if (novoIndice <= 0) novoIndice = 0;
        if (novoIndice > lista.size() - 1) novoIndice = lista.size();

        // 5. Inserir o item na nova posição
        lista.add(novoIndice, itemMovido);

        // 6. Renumerar a propriedade 'ordem' de todos os itens (1 a N)
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).setOrdenacao(i + 1);
        }

        repository.saveAll(lista);

        return lista;
    }

    public Long ultimaOrdem() {
        Optional<Long> max = repository.maxOrdem();
        Long ultimaOrdem = max.isEmpty() ? 0 : max.get();
        return ultimaOrdem;
    }

    public Long ultimaOrdemBloco(Long id) {
        Optional<Long> max = blocoQuemSomosRepository.maxOrdem(id);
        Long ultimaOrdem = max.isEmpty() ? 0 : max.get();
        return ultimaOrdem;
    }
}

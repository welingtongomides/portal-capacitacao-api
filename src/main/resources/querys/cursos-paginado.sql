select * from (
                  select t.*, rownum rw
                  from (
                           select
                               c.ID_CURSO,
                               c.NM_TITULO_CURSO,
                               c.ST_CURSO,
                               c.QT_CARGA_HORARIA,
                               c.FL_PUBLICADO,
                               c.IN_MODALIDADE,
                               c.QT_PRAZO_CONCLUSAO,
                               c.IN_TIPO_INSCRICAO,
                               c.FL_SUSPENCAO_ABANDONO,
                               c.QT_PERIODO_CANCELAMENTO,
                               c.DS_CURSO,
                               c.DS_CONTEUDO,

                               a.ID_ARQUIVO,
                               a.NM_ARQUIVO,
                               a.DT_CADASTRO,
                               a.TP_ARQUIVO,
                               a.FL_TEMPORARIO,
                               a.VL_TAMANHO_ARQUIVO
                           from portal_capacitacao.tb_curso c
                           LEFT JOIN portal_capacitacao.TB_ARQUIVO a ON a.ID_ARQUIVO = c.ID_ARQUIVO_IMAGEM_CAPA
                           where 1 = 1
                             and ((:titulo is null or :titulo = '' or upper(NM_TITULO_CURSO) like :titulo))
                             and ((:status is null or ST_CURSO = :status))
                             and ((:modalidade is null or IN_MODALIDADE = :modalidade))
                             and ((:publicado is null or FL_PUBLICADO = :publicado))
                           order by ID_CURSO desc
                       ) t
              )
where rw >= :rowStart and rw <= :rowEnd

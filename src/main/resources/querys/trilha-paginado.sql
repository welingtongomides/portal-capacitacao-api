select * from (
    select t.*, rownum rw
    from (
           select t.ID_TRILHA_APRENDIZAGEM,
                  t.DS_TITULO,
                  t.DS_DESCRICAO,
                  t.NR_ORDENACAO,
                  t.FL_PUBLICADO,
                  ct.ds_curso
           from TB_TRILHA_APRENDIZAGEM t
                    inner join RL_TRILHA_APRENDIZ_TIPOLOGIA tat on tat.ID_TRILHA_APRENDIZAGEM = t.ID_TRILHA_APRENDIZAGEM
                    left outer join (
               select ct.ID_TIPOLOGIA_CURSO, listagg(c.NM_TITULO_CURSO, ', ') within group (
                   order by c.nm_titulo_curso
                   ) ds_curso
               from TB_CURSO c
                        inner join rl_curso_tipologia ct on ct.ID_CURSO = c.id_curso
               group by ct.ID_TIPOLOGIA_CURSO
           ) ct on ct.ID_TIPOLOGIA_CURSO = tat.ID_TIPOLOGIA_CURSO
           where 1 = 1
             and ((:titulo is null or :titulo = '' or upper(t.ds_titulo) like :titulo))
             and ((:descricao is null or :descricao = '' or upper(t.ds_descricao) like :descricao))
             and ((:publicado is null or t.fl_publicado = :publicado))
           order by t.nr_ordenacao asc
       ) t
    )
where rw >= :rowStart and rw <= :rowEnd

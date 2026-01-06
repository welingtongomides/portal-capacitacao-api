select * from (
    select t.*, rownum rw
    from (
             select t.ID_TRILHA_APRENDIZAGEM,
                    t.DS_TITULO,
                    t.DS_DESCRICAO,
                    t.NR_ORDENACAO,
                    t.FL_PUBLICADO,
                    crs.ds_curso
             from TB_TRILHA_APRENDIZAGEM t
                      inner join (
                 select tat.ID_TRILHA_APRENDIZAGEM, listagg(c.NM_TITULO_CURSO, ', ')
                                                            within group (order by c.nm_titulo_curso) ds_curso
                 from RL_TRILHA_APRENDIZ_TIPOLOGIA tat
                          left outer join RL_CURSO_TIPOLOGIA ct on ct.ID_TIPOLOGIA_CURSO = tat.ID_TIPOLOGIA_CURSO
                          left outer join tb_curso c on c.ID_CURSO = ct.ID_CURSO
                 group by tat.ID_TRILHA_APRENDIZAGEM
             ) crs on crs.ID_TRILHA_APRENDIZAGEM = t.ID_TRILHA_APRENDIZAGEM
           where 1 = 1
             and ((:titulo is null or :titulo = '' or upper(t.ds_titulo) like :titulo))
             and ((:descricao is null or :descricao = '' or upper(t.ds_descricao) like :descricao))
             and ((:publicado is null or t.fl_publicado = :publicado))
           order by t.nr_ordenacao asc
       ) t
    )
where rw >= :rowStart and rw <= :rowEnd

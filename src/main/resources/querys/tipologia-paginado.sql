select * from (
    select t.*, rownum rw
    from (
        select id_tipologia_curso, ds_titulo, nr_ordenacao, fl_publicado
        from portal_capacitacao.TB_TIPOLOGIA_CURSO
        where 1 = 1
          and ((:titulo is null or :titulo = '' or upper(ds_titulo) like :titulo))
          and ((:publicado is null or fl_publicado = :publicado))
        order by nr_ordenacao asc
    ) t
)
where rw >= :rowStart and rw <= :rowEnd

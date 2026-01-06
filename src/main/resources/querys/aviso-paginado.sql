select * from (
    select t.*, rownum rw
    from (
        select id_aviso, ds_titulo, nr_ordenacao, fl_publicado
        from portal_capacitacao.tb_aviso
        where 1 = 1
          and ((:titulo is null or :titulo = '' or upper(ds_titulo) like :titulo))
          and ((:publicado is null or fl_publicado = :publicado))
        order by dt_atualizacao desc
    ) t
)
where rw >= :rowStart and rw <= :rowEnd

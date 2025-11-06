select * from (
    select t.*, rownum rw
    from (
        select id_pergunta_frequente, ds_pergunta, nr_ordenacao, fl_publicado
        from portal_capacitacao.tb_pergunta_frequente
        where 1 = 1
          and ((:pergunta is null or :pergunta = '' or upper(ds_pergunta) like :pergunta))
          and ((:publicado is null or fl_publicado = :publicado))
        order by nr_ordenacao asc
    ) t
)
where rw >= :rowStart and rw <= :rowEnd

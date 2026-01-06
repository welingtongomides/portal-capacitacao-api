select count(1)
from portal_capacitacao.tb_aviso
where 1 = 1
  and ((:titulo is null or :titulo = '' or upper(ds_titulo) like :titulo))
  and ((:publicado is null or fl_publicado = :publicado))

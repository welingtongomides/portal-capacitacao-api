select count(1)
from portal_capacitacao.tb_trilha_aprendizagem
where 1 = 1
  and ((:titulo is null or :titulo = '' or upper(ds_titulo) like :titulo))
  and ((:descricao is null or :descricao = '' or upper(ds_descricao) like :descricao))
  and ((:publicado is null or fl_publicado = :publicado))

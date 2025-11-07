select count(1)
from portal_capacitacao.tb_pergunta_frequente
where 1 = 1
  and ((:pergunta is null or :pergunta = '' or upper(ds_pergunta) like :pergunta))
  and ((:publicado is null or fl_publicado = :publicado))

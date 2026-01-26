select id_pergunta_frequente, ds_pergunta, ds_resposta
from portal_capacitacao.tb_pergunta_frequente
where fl_publicado = 'S'
order by nr_ordenacao asc

select id_quemsomos_bloco, nm_titulo, ds_descricao, tp_tipo_conteudo, fl_exibir_na_pagina
from gescap.tb_quemsomos_bloco
where 1 = 1
   and fl_publicado = 'S'
   and ((id_quemsomos = :quemsomos))
order by nr_ordenacao
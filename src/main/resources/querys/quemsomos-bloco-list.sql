select id_quemsomos_bloco, nm_titulo, ds_descricao, tp_tipo_conteudo
from tb_quemsomos_bloco
where (id_quemsomos = :quemsomos)
order by nr_ordenacao
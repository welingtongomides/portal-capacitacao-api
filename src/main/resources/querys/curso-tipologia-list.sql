select c.id_curso, c.nm_titulo_curso, c.qt_carga_horaria, ct.id_tipologia_curso
from tb_curso c
inner join rl_curso_tipologia ct on ct.id_curso = c.id_curso
where (ct.id_tipologia_curso = :id)
order by c.nm_titulo_curso asc

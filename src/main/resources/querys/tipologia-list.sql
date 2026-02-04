select id_tipologia_curso, ds_titulo
from portal_capacitacao.TB_TIPOLOGIA_CURSO
where FL_PUBLICADO = 'S'
order by nr_ordenacao asc

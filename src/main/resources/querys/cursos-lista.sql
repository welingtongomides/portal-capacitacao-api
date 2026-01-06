select id_curso, nm_titulo_curso
from PORTAL_CAPACITACAO.TB_CURSO
where FL_PUBLICADO = 'S'
order by NM_TITULO_CURSO
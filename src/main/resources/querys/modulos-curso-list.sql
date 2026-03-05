select
    m.id_modulo,
    m.nm_titulo,
    (
        select count(*) from portal_capacitacao.tb_aula a where a.id_modulo = m.id_modulo
    ) as qtd_aulas
from portal_capacitacao.tb_modulo m
where 1 = 1
    and m.FL_PUBLICADO = 'S'
    and ((m.id_curso = :curso))

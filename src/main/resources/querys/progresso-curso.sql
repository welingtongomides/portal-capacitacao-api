select
    (
        select count(*)
        from TB_MODULO m
                 inner join portal_capacitacao.TB_AVALIACAO a on a.ID_MODULO = m.ID_MODULO
        where 1 = 1
          AND ((m.ID_CURSO = :curso))
          and m.FL_PUBLICADO = 'S' and a.FL_PUBLICADO = 'S'
    ) as qt_avaliacao_prevista,
    (
        select count(*)
        from portal_capacitacao.TB_MODULO m
                 inner join portal_capacitacao.TB_AULA a on a.ID_MODULO = m.ID_MODULO
        where 1 = 1
          AND ((m.ID_CURSO = :curso))
          and m.FL_PUBLICADO = 'S' and a.FL_PUBLICADO = 'S'
    ) as qt_aula_prevista,
    (
        select count(*)
        from portal_capacitacao.TB_INSCRICAO_CURSO ic
                 inner join portal_capacitacao.rl_AVALIACAO_curso a on a.id_inscricao_curso = ic.id_inscricao_curso and a.vl_nota is not null
        where 1 = 1
          and ((ic.id_inscricao_curso = :inscricao))
    ) as qt_avaliacao_realizada,
    (
        select count(*)
        from portal_capacitacao.TB_INSCRICAO_CURSO ic
                 inner join portal_capacitacao.rl_Andamento_curso a on a.id_inscricao_curso = ic.id_inscricao_curso
        where 1 = 1
          and ((ic.id_inscricao_curso = :inscricao))
    ) as qt_aula_realizada
from dual
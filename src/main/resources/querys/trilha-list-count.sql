select count(*)
from portal_capacitacao.tb_trilha_aprendizagem t
         inner join (
    select at.ID_TRILHA_APRENDIZAGEM, sum(c.QT_CARGA_HORARIA) as qt_carga_horaria
    from portal_capacitacao.tb_curso c
             inner join portal_capacitacao.RL_CURSO_TIPOLOGIA ct on ct.ID_CURSO = c.ID_CURSO
             inner join portal_capacitacao.TB_TIPOLOGIA_CURSO tc on tc.ID_TIPOLOGIA_CURSO = ct.ID_TIPOLOGIA_CURSO
             inner join portal_capacitacao.RL_TRILHA_APRENDIZ_TIPOLOGIA at on at.ID_TIPOLOGIA_CURSO = tc.ID_TIPOLOGIA_CURSO
    group by at.ID_TRILHA_APRENDIZAGEM
) tt on tt.ID_TRILHA_APRENDIZAGEM = t.id_trilha_aprendizagem
         inner join (
    select distinct tat.ID_TRILHA_APRENDIZAGEM
    from portal_capacitacao.RL_TRILHA_APRENDIZ_TIPOLOGIA tat
             inner join portal_capacitacao.RL_CURSO_TIPOLOGIA ct on ct.ID_TIPOLOGIA_CURSO = tat.ID_TIPOLOGIA_CURSO
             inner join portal_capacitacao.TB_TIPOLOGIA_CURSO tc on tc.ID_TIPOLOGIA_CURSO = ct.ID_TIPOLOGIA_CURSO
             inner join portal_capacitacao.tb_curso c on c.ID_CURSO = ct.ID_CURSO
    where 1 = 1
      and ((:curso is null or upper(c.NM_TITULO_CURSO) like :curso))
) cc on cc.ID_TRILHA_APRENDIZAGEM = t.id_trilha_aprendizagem
         inner join portal_capacitacao.tb_arquivo a on a.ID_ARQUIVO = t.ID_ARQUIVO
where 1 = 1
  and ((:titulo is null or UPPER(t.DS_TITULO) like :titulo))
  and ((:id is null or t.id_trilha_aprendizagem = :id))
  and ((:publicado is null or t.fl_publicado = :publicado))
  and ((:carga is null or tt.qt_carga_horaria <= :carga))

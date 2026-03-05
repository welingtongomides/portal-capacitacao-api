select c.id_curso, c.NM_TITULO_CURSO, c.qt_carga_horaria, c.in_tipo_inscricao,
       c.in_modalidade, c.st_curso, c.ds_curso, qt_prazo_conclusao, a.ds_arquivo_blob,
       CASE
           WHEN 1 = 1 and ((:idConta IS NOT NULL AND :idConta > 0)) THEN
               CASE WHEN
                        ( SELECT COUNT(*)
                          FROM PORTAL_CAPACITACAO.RL_CONTA_CURSO_FAVORITO r
                          WHERE 1 = 1 and r.ID_CURSO = c.ID_CURSO
                            AND ((r.ID_CONTA = :idConta))
                        ) > 0 THEN
                        'S'
                    ELSE
                        'N'
                   END
           ELSE
               'N'
           END AS FAVORITADO
from portal_capacitacao.tb_curso c
inner join (
    select distinct ct.id_curso as id_curso
    from portal_capacitacao.RL_TRILHA_APRENDIZ_TIPOLOGIA at
             inner join portal_capacitacao.RL_CURSO_TIPOLOGIA ct on ct.ID_TIPOLOGIA_CURSO = at.ID_TIPOLOGIA_CURSO
    where 1 = 1 and ((at.ID_TRILHA_APRENDIZAGEM = :trilha))
) cc on cc.id_curso = c.id_curso
left outer join portal_capacitacao.tb_arquivo a on a.id_arquivo = c.id_arquivo_imagem_capa
where c.FL_PUBLICADO = 'S'
order by c.nm_titulo_curso

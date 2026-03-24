SELECT * FROM (
                  SELECT t.*, ROWNUM rw
                  FROM (
                           SELECT DISTINCT
                               c.ID_CURSO,
                               c.NM_TITULO_CURSO,
                               DBMS_LOB.SUBSTR(c.DS_CURSO, 4000, 1) AS DS_CURSO,
                               c.QT_PRAZO_CONCLUSAO,
                               c.QT_CARGA_HORARIA,
                               c.IN_TIPO_INSCRICAO,
                               c.IN_MODALIDADE,
                               c.ST_CURSO,
                               c.ID_ARQUIVO_IMAGEM_CAPA,
                               (select avg(fc.vl_nota)
                                 from portal_capacitacao.TB_FEEDBACK_CURSO fc
                                          inner join portal_capacitacao.TB_INSCRICAO_CURSO ic on ic.ID_INSCRICAO_CURSO = fc.ID_INSCRICAO_CURSO
                                          inner join portal_capacitacao.tb_turma t on t.ID_TURMA = ic.ID_TURMA
                                 where t.ID_CURSO = c.id_curso and ((ic.id_conta = :idConta))) as NOTA,
                               CASE
                               	WHEN (:idConta IS NOT NULL AND :idConta > 0) THEN
                               		CASE WHEN 
                               			( SELECT COUNT(*)
                               			  FROM PORTAL_CAPACITACAO.RL_CONTA_CURSO_FAVORITO r
                               			  WHERE r.ID_CURSO = c.ID_CURSO 
                               			  AND ((r.ID_CONTA = :idConta))
                               			  ) > 0 THEN
                               			  'S'
                               		ELSE
                               			  'N'
                               		END
                               	ELSE
                               		'N'
                                END AS FAVORITADO
                           FROM PORTAL_CAPACITACAO.TB_CURSO c
                           INNER JOIN PORTAL_CAPACITACAO.RL_CONTA_CURSO_FAVORITO rccf ON rccf.id_curso = c.ID_CURSO
                           WHERE 1 = 1
                             AND (( rccf.id_conta = :idConta ))
                             AND (( c.FL_PUBLICADO = :publicado ))
                           ORDER BY c.ID_CURSO DESC
                       ) t
              )
WHERE rw >= :rowStart AND rw <= :rowEnd

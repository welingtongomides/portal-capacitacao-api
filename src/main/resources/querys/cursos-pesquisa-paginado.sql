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
                                where t.ID_CURSO = c.id_curso) as NOTA,
                               CASE
                               	WHEN (:idConta IS NOT NULL AND :idConta > 0) THEN
                               		CASE WHEN 
                               			( SELECT COUNT(*)
                               			  FROM PORTAL_CAPACITACAO.RL_CONTA_CURSO_FAVORITO r
                               			  WHERE r.ID_CURSO = c.ID_CURSO 
                               			  AND r.ID_CONTA = :idConta
                               			  ) > 0 THEN
                               			  'S'
                               		ELSE
                               			  'N'
                               		END
                               	ELSE
                               		'N'
                                END AS FAVORITADO
                           FROM PORTAL_CAPACITACAO.TB_CURSO c
                           left outer JOIN PORTAL_CAPACITACAO.RL_CURSO_TIPOLOGIA rct ON rct.ID_CURSO = c.ID_CURSO
                           left outer JOIN PORTAL_CAPACITACAO.RL_TRILHA_APRENDIZ_TIPOLOGIA rtat ON rtat.ID_TIPOLOGIA_CURSO = rct.ID_TIPOLOGIA_CURSO
                           WHERE 1 = 1
                             AND (( CONTAINS(c.DS_CURSO, :textoLivreContains) > 0 OR UPPER(c.NM_TITULO_CURSO) LIKE :textoLivre ))
                             AND (( rct.ID_TIPOLOGIA_CURSO = :tipologia ))
                             AND (( rtat.ID_TRILHA_APRENDIZAGEM = :trilha ))
                             AND (( c.IN_MODALIDADE = :modalidade ))
                             AND (( c.IN_TIPO_INSCRICAO = :tipoInscricao ))
                             AND (( (:cargaHoraria = 50 AND c.QT_CARGA_HORARIA <= 50)
                             	 	OR
                             	   (:cargaHoraria = 0 AND c.QT_CARGA_HORARIA >= 300)
                             	    OR
                             	   ( c.QT_CARGA_HORARIA <= :cargaHoraria )
                             	 ))
                             AND (( c.FL_PUBLICADO = :publicado ))
                           ORDER BY c.ID_CURSO DESC
                       ) t
              )
WHERE rw >= :rowStart AND rw <= :rowEnd

                   SELECT COUNT(DISTINCT c.ID_CURSO)
                   FROM PORTAL_CAPACITACAO.TB_CURSO c
                   left outer JOIN PORTAL_CAPACITACAO.RL_CURSO_TIPOLOGIA rct ON rct.ID_CURSO = c.ID_CURSO
                   left outer JOIN PORTAL_CAPACITACAO.RL_TRILHA_APRENDIZ_TIPOLOGIA rtat ON rtat.ID_TIPOLOGIA_CURSO = rct.ID_TIPOLOGIA_CURSO
                   WHERE 1 = 1
                     AND (
      						CONTAINS(c.DS_CURSO, :textoLivreContains) > 0
      						OR UPPER(c.NM_TITULO_CURSO) LIKE :textoLivre
  						 )
                     AND ( rct.ID_TIPOLOGIA_CURSO = :tipologia )
                     AND ( rtat.ID_TRILHA_APRENDIZAGEM = :trilha )
                     AND ( c.IN_MODALIDADE = :modalidade )
                     AND ( c.IN_TIPO_INSCRICAO = :tipoInscricao )
                     AND ( (:cargaHoraria = 50 AND c.QT_CARGA_HORARIA <= 50) 
                     	 	OR
                     	   (:cargaHoraria = 0 AND c.QT_CARGA_HORARIA >= 300)
                     	    OR
                     	   ( c.QT_CARGA_HORARIA <= :cargaHoraria )
                     	 )
                     AND ( c.FL_PUBLICADO = :publicado )
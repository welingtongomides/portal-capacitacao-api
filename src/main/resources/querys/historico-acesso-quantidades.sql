SELECT *
FROM
  (SELECT t.*, ROWNUM RW
   FROM
     (
     

		SELECT
		  CASE
		    WHEN pesq.DS_TEXTO_PESQUISADO IS NULL THEN ''
		    WHEN pesq.DS_TEXTO_PESQUISADO IS NOT NULL THEN pesq.DS_TEXTO_PESQUISADO
		  END AS DS_TEXTO_PESQUISADO,
		  pesq.ID_TIPO_DOCUMENTO,
		  pesq.quantidade
		FROM
		  (
		    SELECT
		      p.DS_TEXTO_PESQUISADO,
		      td.ID_TIPO_DOCUMENTO,
		      td.NU_ORDEM,
		      count(1) AS quantidade
		    FROM
		      SILEP.TB_HISTORICO_PESQ_PUBLICA p
		      LEFT JOIN SILEP.TB_TIPO_DOCUMENTO td ON p.ID_TIPO_DOCUMENTO = td.ID_TIPO_DOCUMENTO
		    WHERE
		      1 = 1
		      AND (p.ID_TIPO_DOCUMENTO =:idTipoDocumento)
		      AND (UPPER(p.DS_TEXTO_PESQUISADO) LIKE :texto)
		      AND (trunc(p.DT_PESQUISA) >=:dataInicio)
		      AND (trunc(p.DT_PESQUISA) <=:dataFinal)
		    GROUP BY
		      p.DS_TEXTO_PESQUISADO,
		      td.ID_TIPO_DOCUMENTO,
		      td.NU_ORDEM
		  ) pesq
		ORDER BY
		  pesq.quantidade DESC,
		  pesq.NU_ORDEM ASC,
		  pesq.DS_TEXTO_PESQUISADO ASC
		  

 ) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
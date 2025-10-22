SELECT
	count(1)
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
      AND (UPPER(p.DS_TEXTO_PESQUISADO) LIKE:texto)
      AND (trunc(p.DT_PESQUISA) >=:dataInicio)
      AND (trunc(p.DT_PESQUISA) <=:dataFinal)
    GROUP BY
      p.DS_TEXTO_PESQUISADO,
      td.ID_TIPO_DOCUMENTO,
      td.NU_ORDEM
  ) pesq

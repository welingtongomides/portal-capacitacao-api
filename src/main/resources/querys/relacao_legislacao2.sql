SELECT
  doc.ID_TIPO_DOCUMENTO,
  doc.ANO,
  doc.MES,
  count(1)
FROM
  (
    SELECT
      d.ID_DOCUMENTO,
      d.ID_TIPO_DOCUMENTO,
      EXTRACT(
        MONTH
        FROM
          d.DT_CADASTRO
      ) AS MES,
      EXTRACT(
        YEAR
        FROM
          d.DT_CADASTRO
      ) AS ANO
    FROM
      SILEP.TB_DOCUMENTO d
  ) doc
WHERE 1 =1
   AND (doc.ID_TIPO_DOCUMENTO =:idTipoDocumento)
   AND (doc.ANO = :ano)
GROUP BY
  doc.ID_TIPO_DOCUMENTO,
  doc.ANO,
  doc.MES
ORDER BY
  doc.ANO DESC,
  doc.MES ASC,
  doc.ID_TIPO_DOCUMENTO ASC

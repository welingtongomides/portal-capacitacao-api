SELECT * FROM(
   SELECT t.*, ROWNUM RW
   FROM
     (SELECT t.ID_TIPO_DOCUMENTO,
             t.DS_TIPO_DOCUMENTO,
             t.DS_TIPOLOGIA,
             t.NU_ORDEM,
             t.ST_PUBLICADO
      FROM SILEP.TB_TIPO_DOCUMENTO t
      WHERE 1 = 1
        AND ((UPPER(t.DS_TIPO_DOCUMENTO) LIKE :tipologia) OR (UPPER(t.DS_TIPOLOGIA) LIKE :tipologia))
      ORDER BY t.NU_ORDEM ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
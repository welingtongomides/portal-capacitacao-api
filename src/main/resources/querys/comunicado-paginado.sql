SELECT * FROM(
   SELECT t.*, ROWNUM RW
   FROM
     (SELECT a.ID_COMUNICADO,
             a.DS_TITULO,
             a.DS_COMUNICADO,
             a.NU_ORDEM,
             a.ST_PUBLICADO
      FROM SILEP.TB_COMUNICADO a
      WHERE 1 = 1
       AND (UPPER(a.DS_TITULO) LIKE :titulo) 
       AND (UPPER(a.DS_COMUNICADO) LIKE :descricao)
      ORDER BY a.NU_ORDEM ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
SELECT * FROM(
   SELECT t.*, ROWNUM RW
   FROM
     (SELECT a.ID_SOBRE,
             a.DS_TITULO,
             a.DS_SOBRE,
             a.NU_ORDEM,
             a.ST_PUBLICADO
      FROM SILEP.TB_SOBRE a
      WHERE 1 = 1
       AND (UPPER(a.DS_TITULO) LIKE :titulo) 
       AND (UPPER(a.DS_SOBRE) LIKE :descricao)
      ORDER BY a.NU_ORDEM ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
SELECT * FROM(
   SELECT t.*, ROWNUM RW
   FROM
     (SELECT o.ID_OUTROS_PORTAIS,
             o.DS_TITULO,
             o.DS_LINK,
             o.NU_ORDEM,
             o.ST_PUBLICADO,
             o.ID_IMAGEM
      FROM SILEP.TB_OUTROS_PORTAIS o
      WHERE 1 = 1
       AND (UPPER(o.DS_TITULO) LIKE :titulo) 
      ORDER BY o.NU_ORDEM ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
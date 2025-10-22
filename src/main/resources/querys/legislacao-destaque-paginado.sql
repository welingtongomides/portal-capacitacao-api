SELECT * FROM(
   SELECT t.*, ROWNUM RW
   FROM
     (SELECT l.ID_LEGISLACAO_DESTAQUE,
             l.DS_TITULO,
             l.ST_PUBLICADO,
             l.NU_ORDEM,
             l.DS_ICONE
      FROM SILEP.TB_LEGISLACAO_DESTAQUE l
      WHERE 1 = 1
        AND (UPPER(l.DS_TITULO) LIKE :titulo)
      ORDER BY l.NU_ORDEM ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
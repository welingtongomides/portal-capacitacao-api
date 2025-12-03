SELECT * FROM(
                 SELECT t.*, ROWNUM RW
                 FROM
                     (SELECT qs.ID_QUEMSOMOS,
                             qs.ST_PUBLICADO,
                             qs.NR_ORDENACAO,
                             qs.DT_CRIACAO,
                             qs.DT_ATUALIZACAO,
                             qs.NM_TITULO
                      FROM PORTAL_CAPACITACAO.TB_QUEMSOMOS qs
                      WHERE 1 = 1
                        AND ((:titulo IS NULL OR :titulo = '' OR UPPER(qs.NM_TITULO) LIKE UPPER(:titulo)))
                        AND ((:descricao IS NULL OR :descricao = '' OR UPPER(qs.DS_DESCRICAO) LIKE UPPER(:descricao)))
                        AND ((:publicado IS NULL OR qs.ST_PUBLICADO = :publicado))
                      ORDER BY qs.NR_ORDENACAO ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
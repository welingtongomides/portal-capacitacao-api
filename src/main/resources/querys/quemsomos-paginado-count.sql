SELECT COUNT(1)
FROM PORTAL_CAPACITACAO.TB_QUEMSOMOS qs
WHERE 1 = 1
  AND ((:titulo IS NULL OR :titulo = '' OR UPPER(qs.NM_TITULO) LIKE UPPER(:titulo)))
  AND ((:descricao IS NULL OR :descricao = '' OR UPPER(qs.DS_DESCRICAO) LIKE UPPER(:descricao)))
  AND ((:publicado IS NULL OR qs.ST_PUBLICADO = :publicado))
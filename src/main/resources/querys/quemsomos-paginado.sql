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
                               LEFT JOIN (

                          SELECT ID_QUEMSOMOS,
                                 NM_TITULO,
                                 DS_DESCRICAO,
                                 ROW_NUMBER() OVER (PARTITION BY ID_QUEMSOMOS ORDER BY NR_ORDENACAO ASC) AS rn
                          FROM PORTAL_CAPACITACAO.TB_QUEMSOMOS_BLOCO
                          WHERE NM_TITULO IS NOT NULL
                            AND ((UPPER(NM_TITULO) LIKE UPPER(:titulo)))
                            AND ((UPPER(DS_DESCRICAO) LIKE :descricao))

                      ) qsb ON qsb.ID_QUEMSOMOS = qs.ID_QUEMSOMOS
                          AND qsb.rn = 1
                      WHERE 1 = 1
                        AND ((:titulo IS NULL OR :titulo = '' OR UPPER(qsb.NM_TITULO) LIKE UPPER(:titulo)))
                        AND ((:descricao IS NULL OR :descricao = '' OR UPPER(qsb.DS_DESCRICAO) LIKE :descricao))
                        AND ((:publicado IS NULL OR qs.ST_PUBLICADO = :publicado))
                      ORDER BY qs.NR_ORDENACAO ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
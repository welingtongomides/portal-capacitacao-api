SELECT * FROM(
                 SELECT t.*, ROWNUM RW
                 FROM
                     (SELECT pa.ID_PAGINA_AULA,
                             pa.ID_AULA,
                             pa.FL_PUBLICADO,
                             pa.NR_ORDENACAO,
                             pa.DT_CRIACAO,
                             pa.DT_ATUALIZACAO,
                             pa.NM_TITULO
                      FROM GESCAP.TB_PAGINA_AULA pa
                      WHERE 1 = 1
                        AND ((:idAula IS NULL OR pa.ID_AULA = :idAula))
                        AND ((:titulo IS NULL OR :titulo = '' OR UPPER(pa.NM_TITULO) LIKE UPPER(:titulo)))
                        AND ((:descricao IS NULL OR :descricao = '' OR UPPER(pa.DS_DESCRICAO) LIKE UPPER(:descricao)))
                        AND ((:publicado IS NULL OR pa.FL_PUBLICADO = :publicado))
                      ORDER BY pa.NR_ORDENACAO ASC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd

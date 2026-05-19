SELECT COUNT(1)
FROM GESCAP.TB_PAGINA_AULA pa
WHERE 1 = 1
  AND ((:idAula IS NULL OR pa.ID_AULA = :idAula))
  AND ((:titulo IS NULL OR :titulo = '' OR UPPER(pa.NM_TITULO) LIKE UPPER(:titulo)))
  AND ((:descricao IS NULL OR :descricao = '' OR UPPER(pa.DS_DESCRICAO) LIKE UPPER(:descricao)))
  AND ((:publicado IS NULL OR pa.FL_PUBLICADO = :publicado))

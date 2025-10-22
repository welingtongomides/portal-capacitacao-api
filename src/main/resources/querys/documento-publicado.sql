WITH documentos_unificados AS (
    SELECT ROWNUM AS ORDEM, a.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND (:idSecao > 0 AND EXISTS (
              SELECT 1
              FROM SILEP.RL_LEGI_DEST_SECAO_DOCUMENTO rl
              WHERE rl.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND rl.ID_LEGISLACAO_DESTAQUE_SECAO = :idSecao
          ))
          AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
          AND (
              UPPER(ar.DS_ARQUIVO) LIKE :textoLivre
              OR REPLACE(REPLACE(REPLACE(UPPER(ar.DS_ARQUIVO), '.', ''), '-', ''), '/', '') LIKE :textoLivre
          )
          AND NOT EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
                AND r.ID_DOCUMENTO_VINCULADO IS NOT NULL
                AND r.ST_PUBLICADO = 'S'
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) a
    
   UNION

   SELECT 10000 + ROWNUM, b.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND (:idSecao > 0 AND EXISTS (
              SELECT 1
              FROM SILEP.RL_LEGI_DEST_SECAO_DOCUMENTO rl
              WHERE rl.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND rl.ID_LEGISLACAO_DESTAQUE_SECAO = :idSecao
          ))
          AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
          AND (
              CONTAINS(d.DS_EMENTA, :textoLivreContains) > 0
              OR UPPER(d.DS_EMENTA) LIKE :textoLivre
          )
          AND NOT EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
                AND r.ID_DOCUMENTO_VINCULADO IS NOT NULL
                AND r.ST_PUBLICADO = 'S'
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) b


    UNION

    SELECT 20000 + ROWNUM, c.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND (:idSecao > 0 AND EXISTS (
              SELECT 1
              FROM SILEP.RL_LEGI_DEST_SECAO_DOCUMENTO rl
              WHERE rl.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND rl.ID_LEGISLACAO_DESTAQUE_SECAO = :idSecao
          ))
          AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
          AND UPPER(d.DS_TEXTO_PUBLICACAO) LIKE :textoLivre
          AND NOT EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
                AND r.ID_DOCUMENTO_VINCULADO IS NOT NULL
                AND r.ST_PUBLICADO = 'S'
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) c

  
    UNION

    SELECT 30000 + ROWNUM, d.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND (:idSecao > 0 AND EXISTS (
              SELECT 1
              FROM SILEP.RL_LEGI_DEST_SECAO_DOCUMENTO rl
              WHERE rl.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND rl.ID_LEGISLACAO_DESTAQUE_SECAO = :idSecao
          ))
          AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
          AND EXISTS (
              SELECT 1
              FROM SILEP.TB_DOCUMENTO_PALAVRA_CHAVE p
              WHERE p.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(p.DS_PALAVRA_CHAVE) LIKE :textoLivre
          )
          AND NOT EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
                AND r.ID_DOCUMENTO_VINCULADO IS NOT NULL
                AND r.ST_PUBLICADO = 'S'
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) d

    UNION

    SELECT 40000 + ROWNUM, e.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND (:idSecao > 0 AND EXISTS (
              SELECT 1
              FROM SILEP.RL_LEGI_DEST_SECAO_DOCUMENTO rl
              WHERE rl.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND rl.ID_LEGISLACAO_DESTAQUE_SECAO = :idSecao
          ))
          AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
          AND CONTAINS(ar.DS_ARQUIVO_BLOB, :textoLivreContains) > 0
          AND NOT EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
                AND r.ID_DOCUMENTO_VINCULADO IS NOT NULL
                AND r.ST_PUBLICADO = 'S'
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) e

    UNION

    SELECT 50000 + ROWNUM, f.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) f
    
   UNION

   SELECT 60000 + ROWNUM, g.ID_DOCUMENTO
    FROM (
        SELECT d.ID_DOCUMENTO
        FROM SILEP.TB_DOCUMENTO d
        INNER JOIN SILEP.TB_TIPO_DOCUMENTO tpDoc 
            ON d.ID_TIPO_DOCUMENTO = tpDoc.ID_TIPO_DOCUMENTO AND tpDoc.ST_PUBLICADO = 'S'
        LEFT JOIN (
            SELECT rl.ID_DOCUMENTO, MAX(rl.ID_ARQUIVO) AS ID_ARQUIVO
            FROM SILEP.RL_DOCUMENTO_ARQUIVO rl
            GROUP BY rl.ID_DOCUMENTO
        ) rlArq ON rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
        LEFT JOIN SILEP.TB_ARQUIVO ar ON ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
        WHERE d.ST_PUBLICADO = 'S'
          AND (:idSecao > 0 AND EXISTS (
              SELECT 1
              FROM SILEP.RL_LEGI_DEST_SECAO_DOCUMENTO rl
              WHERE rl.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND rl.ID_LEGISLACAO_DESTAQUE_SECAO = :idSecao
          ))
          AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
          AND (
              CONTAINS(d.DS_OBSERVACOES, :textoLivreContains) > 0
              OR UPPER(d.DS_OBSERVACOES) LIKE :textoLivre
          )
          AND NOT EXISTS (
              SELECT 1
              FROM SILEP.TB_RETIFICACAO_DOCUMENTO r
              WHERE r.ID_DOCUMENTO = d.ID_DOCUMENTO
                AND UPPER(r.DS_ALTERACAO_TEXTO) LIKE :textoLivre
                AND r.ID_DOCUMENTO_VINCULADO IS NOT NULL
                AND r.ST_PUBLICADO = 'S'
          )
        ORDER BY tpDoc.NU_ORDEM ASC, d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO ASC
    ) g
    
)

SELECT 
    sub.ID_DOCUMENTO,
    sub.ID_TIPO_DOCUMENTO,
    sub.ST_PUBLICADO,
    sub.DS_TEXTO_PUBLICACAO,
    sub.DS_OBSERVACOES,
    sub.DS_EMENTA,
    sub.DT_PUBLICACAO,
    sub.DT_CADASTRO
FROM (
    SELECT t.*, ROWNUM RW
    FROM (
        SELECT 
            d.ID_DOCUMENTO,
            d.ID_TIPO_DOCUMENTO,
            d.ST_PUBLICADO,
            d.DS_TEXTO_PUBLICACAO,
            d.DS_OBSERVACOES,
            d.DS_EMENTA,
            d.DT_PUBLICACAO,
            d.DT_CADASTRO
        FROM (
            SELECT 
                ORDEM,
                ID_DOCUMENTO,
                ROW_NUMBER() OVER (PARTITION BY ID_DOCUMENTO ORDER BY ORDEM) AS RN
            FROM documentos_unificados
        ) todos
        INNER JOIN SILEP.TB_DOCUMENTO d ON todos.ID_DOCUMENTO = d.ID_DOCUMENTO
        WHERE RN = 1
        ORDER BY todos.ORDEM
    ) t
) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd

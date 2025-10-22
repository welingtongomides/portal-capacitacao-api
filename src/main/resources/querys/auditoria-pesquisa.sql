SELECT *
FROM (
    SELECT t.*, ROWNUM RW
    FROM (
        SELECT 
            V.ID_VERSAO,
            V.DS_PERFIL_USUARIO,
            V.DS_USUARIO,
            V.DT_REVISAO
        FROM silep.TB_VERSAO_AUDITORIA v
        WHERE 1 = 1
          AND (UPPER(V.DS_USUARIO) LIKE :usuario)
          AND (V.DS_PERFIL_USUARIO = :perfil)
          AND (TRUNC(V.DT_REVISAO) >= :dataInicio)
          AND (TRUNC(V.DT_REVISAO) <= :dataFinal)

          AND (
            1 = :tipoAuditoriaSobre 
            AND EXISTS (
              SELECT sb.ID_SOBRE 
              FROM silep.AU_SOBRE sb 
              WHERE v.ID_VERSAO = sb.ID_VERSAO 
                AND sb.ID_SOBRE = :id
            )
          )

          AND (
            1 = :tipoAuditoriaDocumento 
            AND (
              EXISTS (
                SELECT sb.ID_DOCUMENTO 
                FROM silep.AU_DOCUMENTO sb 
                WHERE v.ID_VERSAO = sb.ID_VERSAO 
                  AND sb.ID_DOCUMENTO = :id
                  
              )
              OR EXISTS (
                SELECT sb.ID_DOCUMENTO_PALAVRA_CHAVE 
                FROM silep.AU_DOCUMENTO_PALAVRA_CHAVE sb 
                WHERE v.ID_VERSAO = sb.ID_VERSAO 
                  AND sb.ID_DOCUMENTO = :id
              )
              OR EXISTS (
                SELECT sb.ID_ARQUIVO 
                FROM silep.AU_ARQUIVO sb 
                INNER JOIN silep.RL_DOCUMENTO_ARQUIVO rl 
                  ON rl.ID_ARQUIVO = sb.ID_ARQUIVO
                WHERE v.ID_VERSAO = sb.ID_VERSAO 
                  AND rl.ID_DOCUMENTO = :id
              )
              OR EXISTS (
                SELECT sb.ID_RETIFICACAO_DOCUMENTO 
                FROM silep.AU_RETIFICACAO_DOCUMENTO sb 
                WHERE v.ID_VERSAO = sb.ID_VERSAO 
                  AND sb.ID_DOCUMENTO = :id
              )
            )
          )
          AND (
            1 = :tipoAuditoriaTipoDocumento
            AND EXISTS (
              SELECT sb.ID_TIPO_DOCUMENTO
              FROM silep.AU_TIPO_DOCUMENTO sb
              WHERE v.ID_VERSAO = sb.ID_VERSAO
                AND sb.ID_TIPO_DOCUMENTO = :id
            )
          )
          AND (
            1 = :tipoAuditoriaLegislacaoDestaque
            AND (
              EXISTS (
                SELECT sb.ID_LEGISLACAO_DESTAQUE
                FROM silep.AU_LEGISLACAO_DESTAQUE sb
                WHERE v.ID_VERSAO = sb.ID_VERSAO
                  AND sb.ID_LEGISLACAO_DESTAQUE = :id
              )
              OR EXISTS (
                SELECT sb.ID_LEGISLACAO_DESTAQUE_SECAO
                FROM silep.AU_LEGISLACAO_DESTAQUE_SECAO sb
                WHERE v.ID_VERSAO = sb.ID_VERSAO
                  AND sb.ID_LEGISLACAO_DESTAQUE = :id
              )
            )
          )

          AND (
            1 = :tipoAuditoriaComunicado
            AND EXISTS (
              SELECT sb.ID_COMUNICADO
              FROM silep.AU_COMUNICADO sb
              WHERE v.ID_VERSAO = sb.ID_VERSAO
                AND sb.ID_COMUNICADO = :id
            )
          )

          AND (
            1 = :tipoAuditoriaOutrosPortais
            AND EXISTS (
              SELECT sb.ID_OUTROS_PORTAIS
              FROM silep.AU_OUTROS_PORTAIS sb
              WHERE v.ID_VERSAO = sb.ID_VERSAO
                AND sb.ID_OUTROS_PORTAIS = :id
            )
          )

        ORDER BY V.DT_REVISAO DESC
    ) t
) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd

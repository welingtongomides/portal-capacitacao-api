SELECT *
FROM
  (SELECT t.*, ROWNUM RW
   FROM
     (SELECT d.ID_DOCUMENTO,
             d.ID_TIPO_DOCUMENTO,
             d.ST_PUBLICADO,
             d.DS_TEXTO_PUBLICACAO,
             d.DS_OBSERVACOES,
             d.DS_EMENTA,
             d.DT_PUBLICACAO,
             d.DT_CADASTRO
      FROM SILEP.TB_DOCUMENTO d
      LEFT JOIN (SELECT rl.ID_DOCUMENTO, max(rl.ID_ARQUIVO) as ID_ARQUIVO FROM SILEP.RL_DOCUMENTO_ARQUIVO rl 
              GROUP BY rl.ID_DOCUMENTO) rlArq  on rlArq.ID_DOCUMENTO = d.ID_DOCUMENTO
      LEFT JOIN SILEP.TB_ARQUIVO ar  on ar.ID_ARQUIVO = rlArq.ID_ARQUIVO
      WHERE 1 = 1
        AND (UPPER(d.DS_EMENTA) LIKE :ementa OR (contains(d.DS_EMENTA,:ementa)>0))
        AND (d.ID_TIPO_DOCUMENTO = :idTipoDocumento)
        AND (UPPER(d.DS_TEXTO_PUBLICACAO) LIKE :textoPublicacao)
        AND (d.ST_PUBLICADO = :situacaoPublicacao)
        AND (d.DT_PUBLICACAO >= :dataPublicacaoInicio)
        AND (d.DT_PUBLICACAO <= :dataPublicacaoFinal)
        AND (EXISTS
         (SELECT p.ID_DOCUMENTO_PALAVRA_CHAVE
          FROM SILEP.TB_DOCUMENTO_PALAVRA_CHAVE p
          WHERE p.ID_DOCUMENTO = d.ID_DOCUMENTO
               AND UPPER(p.DS_PALAVRA_CHAVE) LIKE :palavraChave))
        AND (UPPER(ar.DS_ARQUIVO) LIKE :epigrafe OR REPLACE( REPLACE( REPLACE( UPPER(ar.DS_ARQUIVO),'.', ''),'-', ''),'/', '') LIKE :epigrafe)    
          AND EXISTS (
	  SELECT 
	    doc.ID_DOCUMENTO 
	  FROM 
	    (
	
	       SELECT
		      documento.ID_DOCUMENTO,
		      documento.ID_TIPO_DOCUMENTO,
		      EXTRACT(
		        MONTH
		        FROM
		          v.DT_REVISAO
		      ) AS MES,
		      EXTRACT(
		        YEAR
		        FROM
		          v.DT_REVISAO
		      ) AS ANO
		    FROM
		      SILEP.TB_DOCUMENTO documento
		      INNER JOIN SILEP.AU_DOCUMENTO  aud  ON documento.ID_DOCUMENTO = aud.ID_DOCUMENTO
		      INNER JOIN SILEP.TB_VERSAO_AUDITORIA v ON aud.ID_VERSAO = v.ID_VERSAO 
		      
		    WHERE documento.ST_PUBLICADO = 'S'
		    
		    UNION
		    
		    SELECT
		      documento.ID_DOCUMENTO,
		      documento.ID_TIPO_DOCUMENTO,
		      EXTRACT(
		        MONTH
		        FROM
		          v.DT_REVISAO
		      ) AS MES,
		      EXTRACT(
		        YEAR
		        FROM
		          v.DT_REVISAO
		      ) AS ANO
		    FROM
		      SILEP.TB_DOCUMENTO documento
		      INNER JOIN SILEP.RL_DOCUMENTO_ARQUIVO  rl  ON documento.ID_DOCUMENTO = rl.ID_DOCUMENTO
		       INNER JOIN SILEP.AU_ARQUIVO ar  ON rl.ID_ARQUIVO = ar.ID_ARQUIVO
		      INNER JOIN SILEP.TB_VERSAO_AUDITORIA v ON ar.ID_VERSAO = v.ID_VERSAO
		    WHERE documento.ST_PUBLICADO = 'S'
		    
		
		    UNION
		    
		    SELECT
		      documento.ID_DOCUMENTO,
		      documento.ID_TIPO_DOCUMENTO,
		      EXTRACT(
		        MONTH
		        FROM
		          v.DT_REVISAO
		      ) AS MES,
		      EXTRACT(
		        YEAR
		        FROM
		          v.DT_REVISAO
		      ) AS ANO
		    FROM
		      SILEP.TB_DOCUMENTO documento
		      INNER JOIN SILEP.AU_DOCUMENTO_PALAVRA_CHAVE  p  ON documento.ID_DOCUMENTO = p.ID_DOCUMENTO
		      INNER JOIN SILEP.TB_VERSAO_AUDITORIA v ON p.ID_VERSAO = v.ID_VERSAO
		    WHERE documento.ST_PUBLICADO = 'S'
		    
		    UNION
		      
		    SELECT
		      documento.ID_DOCUMENTO,
		      documento.ID_TIPO_DOCUMENTO,
		      EXTRACT(
		        MONTH
		        FROM
		          v.DT_REVISAO
		      ) AS MES,
		      EXTRACT(
		        YEAR
		        FROM
		          v.DT_REVISAO
		      ) AS ANO
		    FROM
		      SILEP.TB_DOCUMENTO documento
		      INNER JOIN SILEP.AU_RETIFICACAO_DOCUMENTO r  ON documento.ID_DOCUMENTO = r.ID_DOCUMENTO
		      INNER JOIN SILEP.AU_RETIFICACAO_DOCUMENTO ret on r.ID_RETIFICACAO_DOCUMENTO = ret.ID_RETIFICACAO_DOCUMENTO AND ret.ST_PUBLICADO = 'S'
		      INNER JOIN SILEP.TB_VERSAO_AUDITORIA v ON r.ID_VERSAO = v.ID_VERSAO
		    WHERE documento.ST_PUBLICADO = 'S' 
		    
		    UNION
		    
		    SELECT
		      documento.ID_DOCUMENTO,
		      documento.ID_TIPO_DOCUMENTO,
		      EXTRACT(
		        MONTH
		        FROM
		          r.DT_CADASTRO
		      ) AS MES,
		      EXTRACT(
		        YEAR
		        FROM
		           r.DT_CADASTRO
		      ) AS ANO
		    FROM
		      SILEP.TB_DOCUMENTO documento
		      INNER JOIN SILEP.TB_RETIFICACAO_DOCUMENTO r  ON documento.ID_DOCUMENTO = r.ID_DOCUMENTO AND r.ST_PUBLICADO = 'S'
		    WHERE documento.ST_PUBLICADO = 'S' 
	
	
	    ) doc 
	  WHERE 
	    doc.ID_DOCUMENTO = d.ID_DOCUMENTO 
	    AND doc.ANO =:ano 
	    AND (doc.MES =:mes)
	)
        
        
        ORDER BY d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO DESC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
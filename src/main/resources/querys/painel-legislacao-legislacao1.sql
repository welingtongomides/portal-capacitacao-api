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
	            documento.DT_PUBLICACAO
	        ) AS MES, 
	        EXTRACT(
	          YEAR 
	          FROM 
	            documento.DT_PUBLICACAO
	        ) AS ANO 
	      FROM 
	        SILEP.TB_DOCUMENTO documento 
	      WHERE 
	        documento.ST_PUBLICADO = 'S'
	    ) doc 
	  WHERE 
	    doc.ID_DOCUMENTO = d.ID_DOCUMENTO 
	    AND doc.ANO =:ano 
	    AND (doc.MES =:mes)
	)
        
        
        ORDER BY d.DT_PUBLICACAO DESC, ar.DS_ARQUIVO DESC) t) sub
WHERE RW >= :rowStart
  AND RW <= :rowEnd
select * from (
                  select t.*, rownum rw
                  from (
							SELECT 
							  c.NM_USUARIO,
							  c.EM_USUARIO,
							  c.NR_CPF,
							  c.ID_CONTA,
							  cp.ID_CONTA_PERFIL,
							  cp.ID_KEYCLOAK,
							  cp.TP_STATUS_PERFIL,
							  cp.FL_HABILITADO,
							  cp.DT_CADASTRO,
							  cp.DT_APROVACAO,
							  cp.DT_REPROVACAO
							FROM portal_capacitacao.TB_CONTA_PERFIL cp,
							     portal_capacitacao.TB_CONTA c
							WHERE c.ID_CONTA = cp.ID_CONTA
							AND ((:nome is null OR :nome = '') OR UPPER(c.NM_USUARIO) LIKE :nome)
							AND ((:email is null OR :email = '') OR UPPER(c.EM_USUARIO) LIKE :email)
							AND ((:cpf is null OR :cpf = '') OR c.NR_CPF LIKE :cpf)
							AND (:status is null OR cp.TP_STATUS_PERFIL = :status)
							AND (:perfil is null OR cp.ID_KEYCLOAK = :perfil)
							ORDER by cp.TP_STATUS_PERFIL  asc,  cp.DT_CADASTRO asc
                       ) t
              )
where rw >= :rowStart and rw <= :rowEnd
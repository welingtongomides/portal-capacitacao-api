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
							  cp.DT_STATUS,
							  cp.FL_HABILITADO,
							  cp.DT_HABILITADO
							FROM portal_capacitacao.TB_CONTA_PERFIL cp,
							  portal_capacitacao.TB_CONTA c
							WHERE c.ID_CONTA = cp.ID_CONTA
							AND ((:nome is null OR :nome = '') OR c.NM_USUARIO LIKE :nome)
							AND ((:email is null OR :email = '') OR c.EM_USUARIO LIKE :email)
							AND ((:cpf is null OR :cpf = '') OR c.NR_CPF LIKE :cpf)
							AND ((:status is null) OR cp.TP_STATUS_PERFIL = :status)
							AND ((:perfil is null) OR cp.ID_KEYCLOAK = :perfil)
							ORDER by c.NM_USUARIO
                       ) t
              )
where rw >= :rowStart and rw <= :rowEnd
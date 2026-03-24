select * from (
                  select t.*, rownum rw
                  from (
			SELECT 
				c.ID_CONTA,
                c.ID_KEYCLOAK,
                c.NM_USUARIO,
				c.EM_USUARIO,
				c.NR_CPF,
                c.FL_HABILITADO,
                c.DT_CADASTRO
			FROM  portal_capacitacao.TB_CONTA c
			WHERE 1 = 1
			AND ((:nome is null OR :nome = '') OR UPPER(c.NM_USUARIO) LIKE :nome)
			AND ((:email is null OR :email = '') OR UPPER(c.EM_USUARIO) LIKE :email)
			AND ((:cpf is null OR :cpf = '') OR c.NR_CPF LIKE :cpf)
            AND ((:habilitado is null OR :habilitado = '') OR c.FL_HABILITADO LIKE :habilitado)
            AND (:dataInicio is null  OR c.DT_CADASTRO >= :dataInicio)
            AND (:dataFim is null  OR c.DT_CADASTRO <= :dataFim)
			ORDER by c.NM_USUARIO
                       ) t
              )
where rw >= :rowStart and rw <= :rowEnd              
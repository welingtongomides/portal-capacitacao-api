INSERT INTO PORTAL_CAPACITACAO.TB_PARAMETRO
(SG_PARAMETRO, DS_PARAMETRO, VR_PARAMETRO, DT_ATUALIZACAO, NM_USUARIO_ATUALIZACAO, VR_PARAMETRO_PADRAO)
VALUES ('DIAS_CANCEL_INSCRIC', 'Prazo em dias, à partir do registro, para cancelar uma inscrição', '5',
        SYSDATE, NULL, '5');

INSERT INTO PORTAL_CAPACITACAO.TB_PARAMETRO
(SG_PARAMETRO, DS_PARAMETRO, VR_PARAMETRO, DT_ATUALIZACAO, NM_USUARIO_ATUALIZACAO, VR_PARAMETRO_PADRAO)
VALUES ('DIAS_SUSPENSAO', 'Prazo em dias para negar nova inscrição', '5',
        SYSDATE, NULL, '5');

alter table PORTAL_CAPACITACAO.tb_curso add nr_dias_bloqueio_inscr number(3);

alter table PORTAL_CAPACITACAO.tb_curso_aud add nr_dias_bloqueio_inscr number(3);


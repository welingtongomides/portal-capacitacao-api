alter table TB_TRILHA_APRENDIZAGEM add DS_TITULO_CARD varchar(250);

update TB_TRILHA_APRENDIZAGEM set ds_titulo_card = ds_titulo;

commit;

alter table TB_TRILHA_APRENDIZAGEM modify DS_TITULO_CARD not null;

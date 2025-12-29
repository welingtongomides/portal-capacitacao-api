CREATE INDEX "PORTAL_CAPACITACAO"."TB_CURSO_BLOB_IDX" ON
"PORTAL_CAPACITACAO"."TB_CURSO" ("DS_CURSO") 
   INDEXTYPE IS "CTXSYS"."CONTEXT" PARAMETERS ('sync(on commit) filter ctxsys.null_filter section group ctxsys.html_section_group');



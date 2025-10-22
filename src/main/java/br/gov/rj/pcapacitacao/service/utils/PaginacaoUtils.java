package br.gov.rj.pcapacitacao.service.utils;

import br.com.devsuite.spring.dynamicquery.parameters.DynamicParameters;
import br.gov.rj.pcapacitacao.model.dto.PageableRespDto;

public class PaginacaoUtils {

	public static <T> PageableRespDto<T> toPageMap(DynamicParameters param, Integer count, Integer pageNumber,
			Integer pageSize) {

		PageableRespDto<T> resp = new PageableRespDto<T>();
		Integer rowStart;

		Integer rowEnd;

		Integer qtdPaginas = 1;

		if (count > pageSize) {

			qtdPaginas = (count / pageSize);
			if (count % pageSize > 0) {
				qtdPaginas++;
			}

			if (pageNumber>qtdPaginas  ) {
				pageNumber = qtdPaginas;
			}

			rowStart = ((pageNumber - 1) * pageSize) + 1;
			rowEnd = ((pageNumber - 1) * pageSize) + pageSize;

		} else {
			rowStart = 1;
			rowEnd = count;
		}

		param.append("rowStart", rowStart);
		param.append("rowEnd", rowEnd);

		resp.setTotalElements(count);
		resp.setTotalPages(qtdPaginas);
		resp.setPageNumber(pageNumber);
		resp.setPageSize(pageSize);

		return resp;
	}

}

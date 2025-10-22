package br.gov.rj.pcapacitacao.model.dto;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PageableRespDto<T> implements Serializable {

	private static final long serialVersionUID = 1L;
	private Integer pageNumber;
	private Integer pageSize;
	private List<T> content;
	private Integer numberOfElements;
	private Integer totalElements;
	private Integer totalPages;

	public void setContent(List<T> content) {
		this.content = content;
		if (content != null) {
			setNumberOfElements(content.size());
		}
	}
}

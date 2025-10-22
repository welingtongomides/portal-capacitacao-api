package br.gov.rj.pcapacitacao.exception.dto;

public class ExceptionEventDto {

	private String codigo;

	private String mensagem;

	private String caminho = "";

	private String valorRejeitado = "";

	public ExceptionEventDto() {
		super();
	}

	public ExceptionEventDto(String mensagem) {
		this.mensagem = mensagem;
	}

	public ExceptionEventDto(String codigo, String mensagem) {
		this.codigo = codigo;
		this.mensagem = mensagem;
	}

	public String getCaminho() {
		return caminho;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getMensagem() {
		return mensagem;
	}

	public String getValorRejeitado() {
		return valorRejeitado;
	}

	public void setCaminho(String caminho) {
		this.caminho = caminho;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public void setValorRejeitado(String valorRejeitado) {
		this.valorRejeitado = valorRejeitado;
	}

	@Override
	public String toString() {
		return "{codigo=" + codigo + ", mensagem=" + mensagem + ", caminho=" + caminho + ", valorRejeitado="
				+ valorRejeitado + "}";
	}

}

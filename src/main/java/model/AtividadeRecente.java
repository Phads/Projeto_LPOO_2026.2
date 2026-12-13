package model;

import java.time.LocalDateTime;

public class AtividadeRecente {
	private LocalDateTime dataHora;
	private String descricao;

	public AtividadeRecente(LocalDateTime dataHora, String descricao) {
		this.dataHora = dataHora;
		this.descricao = descricao;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public String getDescricao() {
		return descricao;
	}
}

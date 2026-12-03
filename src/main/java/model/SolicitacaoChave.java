package model;

import java.time.LocalDateTime;

public class SolicitacaoChave {
	private int id_solicitacaoChave;
	private Usuario usuario;
	private Chave chave;
	private LocalDateTime horaRetirada;
	private LocalDateTime horaEntrega;

	public SolicitacaoChave(Usuario usuario, Chave chave, LocalDateTime horaRetirada, LocalDateTime horaEntrega) {
		this.usuario = usuario;
		this.chave = chave;
		this.horaRetirada = horaRetirada;
		this.horaEntrega = horaEntrega;
	}

	public int getId() {
		return id_solicitacaoChave;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Chave getChave() {
		return chave;
	}

	public void setChave(Chave chave) {
		this.chave = chave;
	}

	public LocalDateTime getHoraRetirada() {
		return horaRetirada;
	}

	public void setHoraRetirada(LocalDateTime horaRetirada) {
		this.horaRetirada = horaRetirada;
	}
	
	public LocalDateTime getHoraEntrega() {
		return horaEntrega;
	}

	public void setHoraEntrega(LocalDateTime horaEntrega) {
		this.horaEntrega = horaEntrega;
	}

}

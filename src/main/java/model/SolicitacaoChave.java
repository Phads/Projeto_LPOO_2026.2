package model;

import java.time.LocalDateTime;

public class SolicitacaoChave {
	private int id_solicitacaoChave;
	private Usuario usuario;
	private Chave chave;
	private LocalDateTime horaRetirada;
	

	public SolicitacaoChave(Usuario usuario, Chave chave, LocalDateTime horaRetirada) {
		this.usuario = usuario;
		this.chave = chave;
		this.horaRetirada = horaRetirada;
	}

	public int getId() {
		return id_solicitacaoChave;
	}
	public void setId(int id_solicitacaoChave) {
	    this.id_solicitacaoChave = id_solicitacaoChave;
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
	
	
	
	public String getResponsavelExibicao() {
	  if (chave != null && "Perdida".equalsIgnoreCase(chave.getStatus())) {
	        return "Extraviado";
	    }
	    return usuario != null ? usuario.getNome() : "";
	}

}

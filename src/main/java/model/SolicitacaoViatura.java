package model;

public class SolicitacaoViatura {
	private int id_solicitacaoViatura;
	private Usuario usuario;
	private Viatura viatura;
	private String destino;
	
	public SolicitacaoViatura(Usuario usuario, Viatura viatura, String destino) {
		this.usuario = usuario;
		this.viatura = viatura;
		this.destino = destino;
	}
	
	public int getId() {
		return id_solicitacaoViatura;
	}
	
	public Usuario getUsuario() {
		return usuario;
	}
	
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	public Viatura getViatura() {
		return viatura;
	}
	
	public void setViatura(Viatura viatura) {
		this.viatura = viatura;
	}
	
	public String getDestino() {
		return destino;
	}
	
	public void setDestino(String destino) {
		this.destino = destino;
	}

}

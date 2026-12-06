package model;

public class Manutencao {
	private int id_manutencao;
	private Viatura viatura;
	private String descricao;
	private String data;
	
	public Manutencao() {
		
	}
	
	public Manutencao(Viatura viatura, String descricao, String data) {
		this.viatura = viatura;
		this.descricao = descricao;
		this.data = data;
	}
	
	public Manutencao(int id_manutencao, Viatura viatura, String descricao, String data) {
		this.id_manutencao = id_manutencao;
		this.viatura = viatura;
		this.descricao = descricao;
		this.data = data;
	}

	public int getId_manutencao() {
		return id_manutencao;
	}

	public void setId_manutencao(int id_manutencao) {
		this.id_manutencao = id_manutencao;
	}

	public Viatura getViatura() {
		return viatura;
	}

	public void setViatura(Viatura viatura) {
		this.viatura = viatura;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}
	
	
}

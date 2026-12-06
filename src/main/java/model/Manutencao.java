package model;

import java.time.LocalDateTime;

public class Manutencao {
	private int idManutencao;
	private int fkViatura;
	private Viatura viatura;
	private String descricao;
	private LocalDateTime dataEntrada;
	private LocalDateTime dataConclusao;
	private String status;
	private String oficina;
	private String tipo;
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Manutencao() {
		
	}
	
	public Manutencao(Viatura viatura, String tipo, String oficina, String descricao, LocalDateTime dataEntrada, String status) {
		this.viatura = viatura;
		this.tipo = tipo;
		this.oficina = oficina;
		this.descricao = descricao;
		this.dataEntrada = dataEntrada;
		this.status = status;
	}
	
	public Manutencao(int id_manutencao, Viatura viatura, String tipo, String oficina, String descricao, LocalDateTime dataEntrada, LocalDateTime dataConclusao, String status) {
		this.idManutencao = id_manutencao;
		this.viatura = viatura;
		this.tipo = tipo;
		this.oficina = oficina;
		this.descricao = descricao;
		this.dataEntrada = dataEntrada;
		this.dataConclusao = dataConclusao;
		this.status = status;
	}

	public int getIdManutencao() {
		return idManutencao;
	}

	public void setIdManutencao(int idManutencao) {
		this.idManutencao = idManutencao;
	}

	public int getFkViatura() {
		return fkViatura;
	}

	public void setFkViatura(int fkViatura) {
		this.fkViatura = fkViatura;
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

	public LocalDateTime getDataEntrada() {
		return dataEntrada;
	}

	public void setDataEntrada(LocalDateTime dataEntrada) {
		this.dataEntrada = dataEntrada;
	}

	public LocalDateTime getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(LocalDateTime dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	
	
	
}

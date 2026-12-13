package model;

import java.time.LocalDateTime;

public class Viatura {
	private int idViatura;
	private String veiculo;
	private String placa;
	private String status;
	private String destino;
	private int idMotorista;
	private String nomeMotorista;
	private LocalDateTime horaSaida;

	public Viatura() {
	}

	public Viatura(String veiculo, String placa, String status) {
		this.veiculo = veiculo;
		this.placa = placa;
		this.status = status;
	}

	public int getId() {
		return idViatura;
	}

	public int getIdViatura() {
		return idViatura;
	}

	public void setIdViatura(int idViatura) {
		this.idViatura = idViatura;
	}

	public String getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(String veiculo) {
		this.veiculo = veiculo;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getIdMotorista() {
		return idMotorista;
	}

	public void setIdMotorista(int idMotorista) {
		this.idMotorista = idMotorista;
	}

	public String getNomeMotorista() {
		return nomeMotorista;
	}

	public void setNomeMotorista(String nomeMotorista) {
		this.nomeMotorista = nomeMotorista;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public LocalDateTime getHoraSaida() {
		return horaSaida;
	}

	public void setHoraSaida(LocalDateTime horaSaida) {
		this.horaSaida = horaSaida;
	}

	@Override
	public String toString() {
		if (veiculo == null || veiculo.trim().isEmpty()) {
			return placa != null ? placa : "";
		}
		if (placa == null || placa.trim().isEmpty()) {
			return veiculo;
		}
		return veiculo + " - " + placa;
	}

}

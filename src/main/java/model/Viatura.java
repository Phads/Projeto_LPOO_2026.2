package model;

public class Viatura {
	private int idViatura;
	private String veiculo;
	private String placa;
	private String status;
	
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
	
	@Override
	public String toString() {
		return veiculo + " - " + placa;
	}

}

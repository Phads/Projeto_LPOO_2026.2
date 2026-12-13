package model;

public class ResumoVisaoGeral {
	private int salasOcupadas;
	private int totalSalas;
	private int viaturasEmRota;
	private int totalViaturas;
	private int pessoasNoPredio;

	public ResumoVisaoGeral(int salasOcupadas, int totalSalas, int viaturasEmRota, int totalViaturas, int pessoasNoPredio) {
		this.salasOcupadas = salasOcupadas;
		this.totalSalas = totalSalas;
		this.viaturasEmRota = viaturasEmRota;
		this.totalViaturas = totalViaturas;
		this.pessoasNoPredio = pessoasNoPredio;
		
	}

	public int getSalasOcupadas() {
		return salasOcupadas;
	}

	public int getTotalSalas() {
		return totalSalas;
	}
	public int getViaturasEmRota() {
		return viaturasEmRota;
	}

	public int getTotalViaturas() {
		return totalViaturas;
	}
	public int getPessoasNoPredio() {
		return pessoasNoPredio;
	}
}

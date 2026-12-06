package model;

public class Viatura {
	private int id_viatura;
	private String veiculo;
	private String placa;
	private String status;
	
   public Viatura(String veiculo, String placa, String status) {
	   this.veiculo = veiculo;
	   this.placa = placa;
	   this.status = status;
	}	
   public int getId_viatura() {
       return id_viatura;
   }
   
   public void setId(int id_viatura) {
	    this.id_viatura = id_viatura;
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

}

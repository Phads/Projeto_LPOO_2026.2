package model;

public class Chave {
	private int id_chave;
	private String sala;
	private String setor;
	private String status;
	
	
	public Chave(String sala, String status) {
		  this.sala = sala;
	      this.status = status;
	}
	public int getId() {
	        return id_chave;
	 }
	public void setId(int id_chave) {
	    this.id_chave = id_chave;
	}
	 public String getSala() {
	        return sala;
	  }

	  public void setSala(String sala) {
	        this.sala = sala;
	  }

	  public String getStatus() {
	        return status;
	   }

	  public void setStatus(String status) {
	        this.status = status;
	    }
	  public String getSetor() {
	        return setor;
	   }

	  public void setSetor(String setor) {
	        this.setor = setor;
	    }

}

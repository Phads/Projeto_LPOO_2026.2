package model;

import java.time.LocalDateTime;

public class Visitas {
	
	private int id_visitas;
    private String nome;
    private String documento;
    private String tipo;
    private String destino;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSaida;
    private Usuario usuario;
    
   public Visitas(String nome, String documento, String tipo,String destino, LocalDateTime horaEntrada,LocalDateTime horaSaida, Usuario usuario) {   
	   this.nome = nome;
       this.documento = documento;
       this.tipo = tipo;
       this.destino = destino;
       this.horaEntrada = horaEntrada;
       this.horaSaida = horaSaida;
       this.usuario = usuario;
}
   public int getId() {
       return id_visitas;
   }
   public String getNome() {
       return nome;
   }

   public void setNome(String nome) {
       this.nome = nome;
   }

   public String getDocumento() {
       return documento;
   }

   public void setDocumento(String documento) {
       this.documento = documento;
   }

   public String getTipo() {
       return tipo;
   }

   public void setTipo(String tipo) {
       this.tipo = tipo;
   }

   public String getDestino() {
       return destino;
   }

   public void setDestino(String destino) {
       this.destino = destino;
   }

   public LocalDateTime getHoraEntrada() {
       return horaEntrada;
   }

   public void setHoraEntrada(LocalDateTime horaEntrada) {
       this.horaEntrada = horaEntrada;
   }

   public LocalDateTime getHoraSaida() {
       return horaSaida;
   }

   public void setHoraSaida(LocalDateTime horaSaida) {
       this.horaSaida = horaSaida;
   }

   public Usuario getUsuario() {
       return usuario;
   }

   public void setUsuario(Usuario usuario) {
       this.usuario = usuario;
   }  
    
    


}

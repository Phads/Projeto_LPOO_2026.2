package model;

public class Usuario {
	private int id_usuario;
	private String nome;
	private String login;
	private String senha;
	private String role;
	private String patente;
	
  public Usuario(String nome, String login, String senha, String role, String patente) {
	        this.nome = nome;
	        this.login = login;
	        this.senha = senha;
	        this.role = role;
	        this.patente = patente;
	    }
      public int getId() {
	        return id_usuario;
	   }

       public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getLogin() {
	        return login;
	    }

	    public void setLogin(String login) {
	        this.login = login;
	    }

	    public String getSenha() {
	        return senha;
	    }

	    public void setSenha(String senha) {
	        this.senha = senha;
	    }

	    public String getRole() {
	        return role;
	    }

	    public void setRole(String role) {
	        this.role = role;
	    }

	    public String getPatente() {
	        return patente;
	    }

	    public void setPatente(String patente) {
	        this.patente = patente;
	    }

}

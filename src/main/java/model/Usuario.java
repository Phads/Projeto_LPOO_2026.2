package model;

public class Usuario {
	private int idUsuario;
	private String nome;
	private String login;
	private String senha;
	private String role;
	private String status;
	
  public Usuario(String nome, String login, String senha, String role, String status) {
	        this.nome = nome;
	        this.login = login;
	        this.senha = senha;
	        this.role = role;
	        this.status = status;
	    }
  public Usuario() {
  };
  
      public int getIdUsuario() {
	        return idUsuario;
	   }
      public void setIdUsuario(int idUsuario) {
	        this.idUsuario = idUsuario;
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

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
		

}

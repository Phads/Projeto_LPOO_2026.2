package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import data.ConexaoBanco;
import exception.UsuarioException;
import model.Usuario;

public class UsuarioRepository {

public void cadastrarUsuario(Usuario usuario) {
	Connection conn = null;
	PreparedStatement stmt = null;
	ResultSet resultado = null;
   try {
	   conn = ConexaoBanco.getConnection();
	   stmt = conn.prepareStatement("INSERT INTO usuarios (Nome, Login, Senha, Role, Status) VALUES (?, ?, ?, ?, ?)",Statement.RETURN_GENERATED_KEYS);
	   stmt.setString(1, usuario.getNome());
	   stmt.setString(2, usuario.getLogin());
	   stmt.setString(3, usuario.getSenha());
	   stmt.setString(4, usuario.getRole());
	   stmt.setString(5, usuario.getStatus());
	   stmt.execute();
	   
	   resultado = stmt.getGeneratedKeys(); /* recuperando o id autogerado pelo banco */
	   if(resultado.next()) {
		  usuario.setIdUsuario(resultado.getInt(1)); 
	   }
   } catch (Exception exception) {
	   throw new UsuarioException("Erro ao cadastrar usuário, tente mais tarde.");
   } finally {
	   try {
		   if (resultado != null) {
              resultado.close();
	        }
		   if (stmt != null) {
              stmt.close();
          }
		   if (conn != null) {
               conn.close();
           }
   } catch (Exception exception) {
        throw new UsuarioException("Erro ao fechar conexão com o banco de dados.");
	}
  }
 }

public Usuario buscarPorId(int id) {
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet resultado = null;

    try {
        conn = ConexaoBanco.getConnection();
        stmt = conn.prepareStatement( "SELECT * FROM usuarios WHERE idUsuario = ?"
        );
        stmt.setInt(1, id);
        resultado = stmt.executeQuery();
        if (resultado.next()) {
            return mapearUsuario(resultado);
        }
       return null;

    } catch (Exception exception) {
        throw new UsuarioException("Erro ao buscar usuário, tente mais tarde.");
    } finally {
        try {
        	if (resultado != null) {
                resultado.close();
  	        }
  		   if (stmt != null) {
                stmt.close();
            }
  		   if (conn != null) {
                 conn.close();
             }
     } catch (SQLException exception) {
            throw new UsuarioException("Erro ao fechar conexão com o banco de dados.");
        }
    }
}

public Usuario buscarPorLogin(String login) {

    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet resultado = null;
    try {
        conn = ConexaoBanco.getConnection();
        stmt = conn.prepareStatement("SELECT * FROM usuarios WHERE Login = ?");
        stmt.setString(1, login);
        resultado = stmt.executeQuery();
        if (resultado.next()) {
            return mapearUsuario(resultado);
        }
      return null;
} catch (Exception exception) {
        throw new UsuarioException("Erro ao buscar usuário, tente mais tarde.");
    } finally {
        try {
        	if (resultado != null) {
                resultado.close();
  	        }
  		   if (stmt != null) {
                stmt.close();
            }
  		   if (conn != null) {
                 conn.close();
             }
        } catch (SQLException exception) {
            throw new UsuarioException(
                "Erro ao fechar conexão com o banco de dados.");
        }
    }
}

public List<Usuario> listarTodos() {
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet resultado = null;
    List<Usuario> usuarios = new ArrayList<>();
  try {
        conn = ConexaoBanco.getConnection();
        stmt = conn.prepareStatement("SELECT * FROM usuarios");
        resultado = stmt.executeQuery();

        while (resultado.next()) {
            usuarios.add(mapearUsuario(resultado));
        }
        return usuarios;
   } catch (Exception exception) {
        throw new UsuarioException(
            "Erro ao listar usuários, tente mais tarde.");
    } finally {
        try {
        	if (resultado != null) {
                resultado.close();
  	        }
  		   if (stmt != null) {
                stmt.close();
            }
  		   if (conn != null) {
                 conn.close();
             }
        } catch (SQLException exception) {
            throw new UsuarioException(
                "Erro ao fechar conexão com o banco de dados.");
        }
    }
}

public void atualizarUsuario(Usuario usuario) {
    Connection conn = null;
    PreparedStatement stmt = null;
    try {
        conn = ConexaoBanco.getConnection();
      stmt = conn.prepareStatement("UPDATE usuarios SET Nome = ?, Login = ?, Senha = ?, Role = ?, Status = ? WHERE idUsuario = ?");
        stmt.setString(1, usuario.getNome());
        stmt.setString(2, usuario.getLogin());
        stmt.setString(3, usuario.getSenha());
        stmt.setString(4, usuario.getRole());
        stmt.setString(5, usuario.getStatus());
        stmt.setInt(6, usuario.getIdUsuario());
        stmt.executeUpdate();

    } catch (Exception exception) {
        throw new UsuarioException(
            "Erro ao atualizar usuário, tente mais tarde.");
    } finally {
        try {
  		   if (stmt != null) {
                stmt.close();
            }
  		   if (conn != null) {
                 conn.close();
             }
        } catch (SQLException exception) {
            throw new UsuarioException(
                "Erro ao fechar conexão com o banco de dados.");
        }
    }
}

public void excluirUsuario(int id) {
    Connection conn = null;
    PreparedStatement stmt = null;
    try {
        conn = ConexaoBanco.getConnection();
        stmt = conn.prepareStatement("DELETE FROM usuarios WHERE idUsuario = ?");
        stmt.setInt(1, id);
        stmt.executeUpdate();

    } catch (Exception exception) {
        throw new UsuarioException("Erro ao excluir usuário, tente mais tarde.");
    } finally {
        try {
  		   if (stmt != null) {
                stmt.close();
            }
  		   if (conn != null) {
                 conn.close();
             }
        } catch (SQLException exception) {
            throw new UsuarioException(
                "Erro ao fechar conexão com o banco de dados.");
        }
    }
}

private Usuario mapearUsuario(ResultSet resultado) throws Exception {

	  Usuario usuario = new  Usuario(
        
        resultado.getString("Nome"),
        resultado.getString("Login"),
        resultado.getString("Senha"),
        resultado.getString("Role"),
        resultado.getString("Status")
  );
    usuario.setIdUsuario(resultado.getInt("idUsuario"));

    return usuario;
}
}
	



package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import data.ConexaoBanco;
import exception.ChaveException;
import exception.UsuarioException;
import model.Chave;

public class ChaveRepository {
	

public void cadastrarChave(Chave chave) {
	Connection conn = null;
	PreparedStatement stmt = null;
	ResultSet resultado = null;
	
	try {
		conn = ConexaoBanco.getConnection();	
		String sql = "INSERT INTO chaves (Sala, Setor, Status) VALUES (?, ?, ?)";
		stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
		stmt.setString(1, chave.getSala());
        stmt.setString(2, chave.getSetor());
        stmt.setString(3, chave.getStatus());
        stmt.execute();
        resultado = stmt.getGeneratedKeys();
       if(resultado.next()) {
    	   chave.setId(resultado.getInt(1));
       }
	}catch(Exception e){
		throw new ChaveException("Erro ao cadastrar chave!");
	}
	finally {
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
        throw new ChaveException("Erro ao fechar conexão com o banco de dados.");}
	}
	
}

public Chave buscarporId(int id) {
	Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet resultado = null;
    
    try {
    	conn = ConexaoBanco.getConnection();
    	String sql = "SELECT * FROM chaves WHERE idChaves = ?";
    	stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        resultado = stmt.executeQuery();
        if (resultado.next()) {
            return mapearChave(resultado);
        }
        return null;
    }catch(Exception e) {
        throw new ChaveException("Erro ao buscar chave!", e);	
    }finally {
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
            throw new ChaveException("Erro ao fechar conexão com o banco de dados.");}
    	}	
    }
 	
public  List<Chave> listarTodas(){
	 Connection conn = null;
     PreparedStatement stmt = null;
     ResultSet resultado = null;
     List<Chave> chaves = new ArrayList<>();
     
     try {
    	 conn = ConexaoBanco.getConnection();
    	 String sql = "SELECT * FROM chaves ORDER BY Sala";
    	 stmt = conn.prepareStatement(sql);
    	 resultado = stmt.executeQuery();
    	  while (resultado.next()) {
              chaves.add(mapearChave(resultado));
          }
    	  return chaves;
        }catch(Exception e) {
        	throw new ChaveException("Erro ao listar chaves!");	
        }finally {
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
                throw new ChaveException("Erro ao fechar conexão com o banco de dados.");}
        	}

}

public void atualizarChave(Chave chave) {
	Connection conn = null;
    PreparedStatement stmt = null;
    
    try {
       conn = ConexaoBanco.getConnection();	
       String sql = "UPDATE chaves SET Sala = ?, Setor = ?, Status = ? WHERE idChaves = ?";
       stmt = conn.prepareStatement(sql);
       stmt.setString(1, chave.getSala());
       stmt.setString(2, chave.getSetor());
       stmt.setString(3, chave.getStatus());
       stmt.setInt(4, chave.getId());
       int linhas = stmt.executeUpdate();
       if (linhas == 0) {
           throw new ChaveException("Chave não encontrada!");
       }
    }catch(Exception e) {
    	throw new ChaveException("Erro ao atualizar chave!");
    	
    } finally {
    	try {
    		   if (stmt != null) {
                stmt.close();
            }
    		   if (conn != null) {
                 conn.close();
             }
        } catch (SQLException exception) {
            throw new ChaveException("Erro ao fechar conexão com o banco de dados.");}
    	}
    	
    }
 
public void atualizarStatus(int idChave, String status) {

    String sql = "UPDATE chaves SET Status = ? WHERE idChaves = ?";
    try (Connection conn = ConexaoBanco.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, status);
        stmt.setInt(2, idChave);
        int linhas = stmt.executeUpdate();
        if (linhas == 0) {
            throw new ChaveException("Chave não encontrada!");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        throw new ChaveException(
            "Erro ao atualizar status da chave! ");
    }
}

private Chave mapearChave(ResultSet resultado) throws SQLException {
    Chave chave = new Chave(resultado.getString("Sala"),resultado.getString("Status"));
    chave.setId(resultado.getInt("idChaves"));
    chave.setSetor(resultado.getString("Setor"));
    return chave;
}

}


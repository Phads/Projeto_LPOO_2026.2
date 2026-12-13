package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import data.ConexaoBanco;
import exception.SolicitacaoChaveException;
import exception.UsuarioException;
import model.Chave;
import model.SolicitacaoChave;
import model.Usuario;

public class SolicitacaochaveRepository {

 public void cadastrarSolicitacao(SolicitacaoChave solicitacao) {
	 Connection conn = null;
     PreparedStatement stmtChave = null;
     PreparedStatement stmtSolicitacao = null;
     ResultSet resultado = null;
     try {
    	 conn = ConexaoBanco.getConnection();
    	 conn.setAutoCommit(false);
    	 String sqlChave = "UPDATE chaves SET Status = 'Ocupada' WHERE idChaves = ? AND Status = 'Disponivel'";
    	 stmtChave = conn.prepareStatement(sqlChave);
         stmtChave.setInt(1, solicitacao.getChave().getId());
         int linhas = stmtChave.executeUpdate();
         if (linhas == 0) {
             throw new SolicitacaoChaveException("Chave indisponível ou não encontrada!");
         }
         String sql = "INSERT INTO solicitacao_chave (idChaves, idUsuario, Hora_retirada) VALUES (?, ?, ?)";
         stmtSolicitacao = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); 
         stmtSolicitacao.setInt(1, solicitacao.getChave().getId());
         stmtSolicitacao.setInt(2, solicitacao.getUsuario().getIdUsuario());
         stmtSolicitacao.setTimestamp(3, Timestamp.valueOf(solicitacao.getHoraRetirada()));
         
         stmtSolicitacao.executeUpdate();
         resultado = stmtSolicitacao.getGeneratedKeys();
         if (resultado.next()) {
             solicitacao.setId(resultado.getInt(1));
         }
         conn.commit();
         
     }catch(Exception e) {
    	    try {
                if (conn != null) conn.rollback();
            } catch (SQLException erro) {
                e.addSuppressed(erro);
            }
            if (e instanceof SolicitacaoChaveException) {
                throw (SolicitacaoChaveException) e;
            }
            throw new SolicitacaoChaveException("Erro ao cadastrar solicitação de chave!"); 
     } finally {
    	 try {
    			if (resultado != null) {
    	            resultado.close();
    		        }
    			   if (stmtSolicitacao != null) {
    				   stmtSolicitacao.close();
    	        }
    			   if (stmtChave != null) {
    				   stmtChave.close();
    	        }
    			   if (conn != null) {
    	             conn.close();
    	         }
    	    } catch (SQLException exception) {
    	        throw new SolicitacaoChaveException("Erro ao fechar conexão com o banco de dados.");}
    		}
     }
     
 public SolicitacaoChave buscarPorId(int id) {
     Connection conn = null;
     PreparedStatement stmt = null;
     ResultSet resultado = null;
     
     try {
    	 conn = ConexaoBanco.getConnection();
    	 String sql = "SELECT s.idSolicitacao_chave,s.Hora_retirada, u.idUsuario, u.Nome, c.idChaves, c.Sala, c.Setor, c.Status AS statusChave FROM solicitacao_chave s "
                 + "INNER JOIN usuarios u ON s.idUsuario = u.idUsuario "
                 + "INNER JOIN chaves c ON s.idChaves = c.idChaves "
                 + "WHERE s.idSolicitacao_chave = ?";
    	 stmt = conn.prepareStatement(sql);
         stmt.setInt(1, id);
         resultado = stmt.executeQuery();
         if (resultado.next()) {
             return mapearSolicitacao(resultado);
         }
         return null; 
     }catch(Exception e) {
    	 throw new SolicitacaoChaveException( "Erro ao buscar solicitação!" ); 
    	 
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
    	        throw new SolicitacaoChaveException("Erro ao fechar conexão com o banco de dados.");}
    		}
     }
 
 public List<SolicitacaoChave> listartodas(){
	   Connection conn = null;
       PreparedStatement stmt = null;
       ResultSet resultado = null;
       List<SolicitacaoChave> solicitacoes = new ArrayList<>(); 
       try {
    	 conn = ConexaoBanco.getConnection();   
    	 String sql = "SELECT s.idSolicitacao_chave, "
                 + "s.Hora_retirada,u.idUsuario, u.Nome,c.idChaves, c.Sala, c.Setor, c.Status AS statusChave FROM solicitacao_chave s "
                 + "INNER JOIN usuarios u ON s.idUsuario = u.idUsuario "
                 + "INNER JOIN chaves c ON s.idChaves = c.idChaves "
                 + "ORDER BY s.Hora_retirada DESC";
    	 stmt = conn.prepareStatement(sql);
         resultado = stmt.executeQuery();
         while (resultado.next()) {
             solicitacoes.add(mapearSolicitacao(resultado));
         }
         return solicitacoes;
       }catch(Exception e) {
    	   throw new SolicitacaoChaveException("Erro ao listar solicitações de chaves!");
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
   	        throw new SolicitacaoChaveException("Erro ao fechar conexão com o banco de dados.");}
   		}
    	   
       }
       
 public void finalizarSolicitacao(int id,int idUsuario) {
	 Connection conn = null;
     PreparedStatement stmtChave = null;
     try {
    	 conn = ConexaoBanco.getConnection();
         conn.setAutoCommit(false); 
         String sql =
                 "UPDATE chaves c " +
                 "INNER JOIN solicitacao_chave s " +
                 "ON c.idChaves = s.idChaves " +
                 "SET c.Status = 'Disponivel' " +
                 "WHERE s.idSolicitacao_chave = ? " +
                 "AND s.idUsuario = ? " +
                 "AND c.Status = 'Ocupada'";
             stmtChave = conn.prepareStatement(sql);
             stmtChave.setInt(1, id);
             stmtChave.setInt(2, idUsuario);
            int linhas =  stmtChave.executeUpdate();
            if (linhas == 0) {
                throw new SolicitacaoChaveException("Solicitação não encontrada ou chave não está ocupada!");
            }
             conn.commit();
     }catch(Exception e) {
    	 try {
             if (conn != null) {
                 conn.rollback();
             }
         } catch (SQLException erro) {
             e.addSuppressed(erro);
         }
         if (e instanceof SolicitacaoChaveException) {
             throw (SolicitacaoChaveException) e;
         }
         throw new SolicitacaoChaveException("Erro ao finalizar solicitação!");	 
    	 
     } finally{
    	  try {
     			   if (stmtChave != null) {
     				  stmtChave.close();
     	        }
     			   if (conn != null) {
     	             conn.close();
     	         }
     	    } catch (SQLException exception) {
     	        throw new SolicitacaoChaveException("Erro ao fechar conexão com o banco de dados.");}
     		}
    	 
     }

 public void marcarPerdida(int idSolicitacao) {
	 Connection conn = null;
     PreparedStatement stmt = null;
     
     try {
    	 conn = ConexaoBanco.getConnection();
    	 String sql = "UPDATE chaves c "
                 + "INNER JOIN solicitacao_chave s "
                 + "ON c.idChaves = s.idChaves "
                 + "SET c.Status = 'Perdida' "
                 + "WHERE s.idSolicitacao_chave = ?";
    	 stmt = conn.prepareStatement(sql);
         stmt.setInt(1, idSolicitacao); 
         int linhas = stmt.executeUpdate();
         if (linhas == 0) {
             throw new SolicitacaoChaveException("Solicitação não encontrada ou já finalizada!");
         }
 }catch(Exception e) {
	 throw new SolicitacaoChaveException("Erro ao registrar chave extraviada!" );
	 } finally {
		  try {
			   if (stmt != null) {
				  stmt.close();
	        }
			   if (conn != null) {
	             conn.close();
	         }
	    } catch (SQLException exception) {
	        throw new SolicitacaoChaveException("Erro ao fechar conexão com o banco de dados.");}
		}
		 
	 }
 
 public List<SolicitacaoChave> listarEstadoChaves() {

	    Connection conn = null;
	    PreparedStatement stmt = null;
	    ResultSet resultado = null;
	    List<SolicitacaoChave> solicitacoes = new ArrayList<>();
	    try {
	        conn = ConexaoBanco.getConnection();
	        String sql =
	   "SELECT s.idSolicitacao_chave, s.Hora_retirada,u.idUsuario, u.Nome, u.Login, u.Senha, u.Role, u.Status,c.idChaves, c.Sala, c.Setor, c.Status AS statusChave FROM chaves c " +
	            "LEFT JOIN ( " +
	            "   SELECT sc.* " +
	            "   FROM solicitacao_chave sc " +
	            "   INNER JOIN ( " +
	            "       SELECT idChaves, MAX(idSolicitacao_chave) AS ultima " +
	            "       FROM solicitacao_chave " +
	            "       GROUP BY idChaves " +
	            "   ) ult ON sc.idSolicitacao_chave = ult.ultima " +
	            ") s ON c.idChaves = s.idChaves " +
	            "LEFT JOIN usuarios u ON s.idUsuario = u.idUsuario " +
	            "ORDER BY c.Sala";
	        stmt = conn.prepareStatement(sql);
	        resultado = stmt.executeQuery();
	        while (resultado.next()) {
	            solicitacoes.add(mapearSolicitacao(resultado));
	        }
	        return solicitacoes;
	    } catch (Exception e) {
	        throw new SolicitacaoChaveException("Erro ao listar situação das chaves!" +e.getMessage());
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
	      	        throw new SolicitacaoChaveException("Erro ao fechar conexão com o banco de dados.");       
	    }}
	} 
 
 private SolicitacaoChave mapearSolicitacao(ResultSet resultado)
         throws SQLException {
	 Usuario usuario = null;
	 int idUsuario = resultado.getInt("idUsuario");
	    if (!resultado.wasNull()) {
	        usuario = new Usuario(
	            resultado.getString("Nome"),
	            resultado.getString("Login"),
	            resultado.getString("Senha"),
	            resultado.getString("Role"),
	            resultado.getString("Status")
	        );
	        usuario.setIdUsuario(idUsuario);
	    }
     Chave chave = new Chave(
         resultado.getString("Sala"),
         resultado.getString("statusChave")
     );
     chave.setId(resultado.getInt("idChaves"));
     chave.setSetor(resultado.getString("Setor"));
     Timestamp retirada = resultado.getTimestamp("Hora_retirada");
     LocalDateTime horaRetirada = null;
     if (retirada != null) {
         horaRetirada = retirada.toLocalDateTime();
     }
     SolicitacaoChave solicitacao = new SolicitacaoChave(usuario,chave,horaRetirada);
     solicitacao.setId(resultado.getInt("idSolicitacao_chave"));
     return solicitacao;
 }

}
 
 
 
	



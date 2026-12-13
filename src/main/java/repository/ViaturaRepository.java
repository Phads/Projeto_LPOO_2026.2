package repository;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import data.ConexaoBanco;
import exception.ViaturaException;
import model.Viatura;

public class ViaturaRepository {

	public void cadastrarViatura(Viatura viatura) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultado = null;

		try {
			conn = ConexaoBanco.getConnection();
			String sql = "INSERT INTO viaturas (Veiculo, Placa, Status) VALUES (?, ?, ?)";
			stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			stmt.setString(1, viatura.getVeiculo());
			stmt.setString(2, viatura.getPlaca());
			stmt.setString(3, viatura.getStatus());
			stmt.execute();
			resultado = stmt.getGeneratedKeys();
			if (resultado.next()) {
				viatura.setIdViatura(resultado.getInt(1));
			}

		} catch (SQLException e) {
			throw new ViaturaException("Erro ao cadastrar viatura!", e);
		}
		finally {
			try {
				if(resultado != null) {
					resultado.close();
				}
					
				if (stmt != null) {
					stmt.close();
				}
					
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException exception) {
				throw new ViaturaException("Erro ao fechar conexão com o banco de dados.");
			}
		}
	}
	
	public Viatura buscarporId(int id) {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultado = null;
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "SELECT v.*, sv.fk_solic_Usuario AS idMotorista, u.Nome AS nomeMotorista, sv.Hora_retirada AS horaSaida, sv.Destino AS destino "
					+ "FROM viaturas v "
					+ "LEFT JOIN solicitacao_viatura sv ON v.IdViatura = sv.fk_solic_Viatura AND sv.Hora_devolucao IS NULL "
					+ "LEFT JOIN usuarios u ON sv.fk_solic_Usuario = u.idUsuario "
					+ "WHERE v.IdViatura = ?";
			stmt = conn.prepareStatement(sql);
	        stmt.setInt(1, id);
	        resultado = stmt.executeQuery();
	        if (resultado.next()) {
				return mapearViatura(resultado);
			}
	        return null;
		}catch (Exception e) {
			throw new ViaturaException("Erro ao buscar viatura!", e);
		}finally {
			try {
				if(resultado != null) {
					resultado.close();
				}
					
				if (stmt != null) {
					stmt.close();
				}
					
				if (conn != null) {
					conn.close();
				}
			} catch (Exception exception) {
				throw new ViaturaException("Erro ao fechar conexão com o banco de dados.");}
			}
		}
	
	public List<Viatura> listarViaturas(){
		Connection conn = null;
	    PreparedStatement stmt = null;
	    ResultSet resultado = null;
	    List<Viatura> viaturas = new ArrayList<>();
	    
	    try {
			conn = ConexaoBanco.getConnection();
			String sql = "SELECT v.*, sv.fk_solic_Usuario AS idMotorista, u.Nome AS nomeMotorista, sv.Hora_retirada AS horaSaida, sv.Destino AS destino "
					+ "FROM viaturas v "
					+ "LEFT JOIN solicitacao_viatura sv ON v.IdViatura = sv.fk_solic_Viatura AND sv.Hora_devolucao IS NULL "
					+ "LEFT JOIN usuarios u ON sv.fk_solic_Usuario = u.idUsuario";;
			stmt = conn.prepareStatement(sql);
			resultado = stmt.executeQuery();
			while (resultado.next()) {
				viaturas.add(mapearViatura(resultado));
			}
			return viaturas;
		} catch (Exception e) {
			throw new ViaturaException("Erro ao listar viaturas!");
		}finally {
			try {
				if(resultado != null) {
					resultado.close();
				}
					
				if (stmt != null) {
					stmt.close();
				}
					
				if (conn != null) {
					conn.close();
				}
			} catch (Exception exception) {
				throw new ViaturaException("Erro ao fechar conexão com o banco de dados.");}
			}
		}
	
	public void atualizarViatura(Viatura viatura) {
		Connection conn = null;
		PreparedStatement stmt =null;
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "UPDATE viaturas SET Veiculo = ?, Placa = ?, Status = ? WHERE idViatura = ?";
			stmt = conn.prepareStatement(sql);
			stmt.setString(1, viatura.getVeiculo());
			stmt.setString(2, viatura.getPlaca());
			stmt.setString(3, viatura.getStatus());
			stmt.setInt(4, viatura.getIdViatura());
			int linhas = stmt.executeUpdate();
			if (linhas == 0) {
				throw new ViaturaException("Viatura não encontrada!");
			}
		} catch (Exception e) {
			throw new ViaturaException("Erro ao atualizar viatura!");
		}finally {
	    	try {
	    		   if (stmt != null) {
	                stmt.close();
	            }
	    		   if (conn != null) {
	                 conn.close();
	             }
	        } catch (SQLException exception) {
	            throw new ViaturaException("Erro ao fechar conexão com o banco de dados.");}
	    	}
	}
	public void excluirViatura(int id) {
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			conn = ConexaoBanco.getConnection();
			String sql = "DELETE FROM viaturas WHERE IdViatura = ?";
			stmt = conn.prepareStatement(sql);
			stmt.setInt(1, id);
			int linhas = stmt.executeUpdate();
			if (linhas == 0) {
				throw new ViaturaException("Viatura não encontrada!");
			}
		} catch (SQLException e) {
			throw new ViaturaException("Erro ao excluir viatura! Verifique se ela possui histórico ou solicitações vinculadas.", e);
		} finally {
			try {
				if (stmt != null) {
					stmt.close();
				}
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException exception) {
				throw new ViaturaException("Erro ao fechar conexão com o banco de dados.");
			}
		}
	}
	
	private Viatura mapearViatura(ResultSet resultado) throws SQLException {
	    Viatura viatura = new Viatura();
	    viatura.setIdViatura(resultado.getInt("idViatura"));
	    viatura.setVeiculo(resultado.getString("Veiculo"));
	    viatura.setPlaca(resultado.getString("Placa"));
	    viatura.setStatus(resultado.getString("Status"));
	    viatura.setIdMotorista(resultado.getInt("idMotorista"));
	    viatura.setNomeMotorista(resultado.getString("nomeMotorista"));
	    viatura.setDestino(resultado.getString("destino"));
	    java.sql.Timestamp ts = resultado.getTimestamp("horaSaida");
	    if (ts != null) {
	    	viatura.setHoraSaida(ts.toLocalDateTime());
	    }
	    return viatura;
	}
	
	public void registrarSaida(int idViatura, int idUsuario, String destino) {
		String sqlSolic = "INSERT INTO solicitacao_viatura (fk_solic_Viatura, fk_solic_Usuario, Hora_retirada, Destino) VALUES (?, ?, NOW(), ?)";
		String sqlViatura = "UPDATE viaturas SET Status = 'Em Rota' WHERE IdViatura = ?";

		try (Connection conn = ConexaoBanco.getConnection();
			 PreparedStatement stmtSolic = conn.prepareStatement(sqlSolic);
			 PreparedStatement stmtViatura = conn.prepareStatement(sqlViatura)) {

			stmtSolic.setInt(1, idViatura);
			stmtSolic.setInt(2, idUsuario);
			stmtSolic.setString(3, destino);
			stmtSolic.executeUpdate();

			stmtViatura.setInt(1, idViatura);
			stmtViatura.executeUpdate();

		} catch (SQLException e) {
			throw new ViaturaException("Erro ao registrar saída da viatura!", e);
		}
	}

	public void registrarRetorno(int idViatura) {
		String sqlSolic = "UPDATE solicitacao_viatura SET Hora_devolucao = NOW() WHERE fk_solic_Viatura = ? AND Hora_devolucao IS NULL";
		String sqlViatura = "UPDATE viaturas SET Status = 'Na Base' WHERE IdViatura = ?";

		try (Connection conn = ConexaoBanco.getConnection();
			 PreparedStatement stmtSolic = conn.prepareStatement(sqlSolic);
			 PreparedStatement stmtViatura = conn.prepareStatement(sqlViatura)) {

			stmtSolic.setInt(1, idViatura);
			stmtSolic.executeUpdate();

			stmtViatura.setInt(1, idViatura);
			stmtViatura.executeUpdate();

		} catch (SQLException e) {
			throw new ViaturaException("Erro ao registrar retorno da viatura!", e);
		}
	}
		
}

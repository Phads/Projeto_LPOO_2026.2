package repository;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import data.ConexaoBanco;
import exception.ChaveException;
import exception.ViaturaException;
import model.Chave;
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
			String sql = "SELECT * FROM viaturas WHERE idViatura = ?";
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
			String sql = "SELECT * FROM viaturas";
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
			int linhas = stmt.executeUpdate();
			if (linhas == 0) {
				throw new ChaveException("Viatura não encontrada!");
			}
		} catch (Exception e) {
			throw new ChaveException("Erro ao atualizar viatura!");
		}finally {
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
	
	private Viatura mapearViatura(ResultSet resultado) throws SQLException {
	    Viatura viatura = new Viatura();
	    viatura.setIdViatura(resultado.getInt("idViaturas")); // Confira no Workbench o nome exato da PK (ex: idViaturas, id_viatura ou id)
	    viatura.setVeiculo(resultado.getString("Veiculo"));
	    viatura.setPlaca(resultado.getString("Placa"));
	    viatura.setStatus(resultado.getString("Status"));
	    return viatura;
	}
		
	}

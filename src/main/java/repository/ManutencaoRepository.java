package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import data.ConexaoBanco;
import exception.ManutencaoException;
import exception.ViaturaException;
import model.Manutencao;
import model.Viatura;

public class ManutencaoRepository {
	
	public void cadastrarManutencao(Manutencao manutencao) {
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "INSERT INTO manutencao (fk_viatura, tipo, oficina, descricao, data_entrada, status) VALUES (?, ?, ?, ?, ?, ?)";
			stmt = conn.prepareStatement(sql);
			stmt.setInt(1, manutencao.getViatura().getIdViatura());
			stmt.setString(2, manutencao.getTipo());
			stmt.setString(3, manutencao.getOficina());
			stmt.setString(4, manutencao.getDescricao());
			stmt.setTimestamp(5, Timestamp.valueOf(manutencao.getDataEntrada()));
			stmt.setString(6, manutencao.getStatus());
			stmt.execute();
		} catch (Exception e) {
			throw new ManutencaoException("Erro ao cadastrar manutenção!", e);
		}
		finally {
			try {	
				if (stmt != null) {
					stmt.close();
				}
					
				if (conn != null) {
					conn.close();
				}
			}catch (SQLException exception) {
				throw new ManutencaoException("Erro ao fechar conexão com o banco de dados.");
			}
		}
	}
	
	public List<Manutencao> listarManutencoes() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultado = null;
		List<Manutencao> manutencoes = new ArrayList<>();
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "SELECT m.idManutencao, m.fk_viatura, m.tipo, m.oficina, m.descricao, m.data_entrada, m.data_conclusao, m.status, v.Veiculo, v.Placa, v.Status AS status_viatura FROM manutencao m INNER JOIN viaturas v ON m.fk_viatura = v.IdViatura ORDER BY m.data_entrada DESC"; 
			stmt = conn.prepareStatement(sql);
			resultado = stmt.executeQuery();
			while (resultado.next()) {
				Viatura viatura = new Viatura();
				viatura.setIdViatura(resultado.getInt("fk_viatura"));
				viatura.setVeiculo(resultado.getString("Veiculo"));
				viatura.setPlaca(resultado.getString("Placa"));
				viatura.setStatus(resultado.getString("status_viatura"));
				
				Manutencao manutencao = new Manutencao();
				manutencao.setIdManutencao(resultado.getInt("idManutencao"));
				manutencao.setViatura((viatura));
				manutencao.setTipo(resultado.getString("tipo"));
				manutencao.setOficina(resultado.getString("oficina"));
				manutencao.setDescricao(resultado.getString("descricao"));
				manutencao.setStatus(resultado.getString("status"));
				
				
				Timestamp tsEntrada = resultado.getTimestamp("data_entrada");
				if (tsEntrada != null) {
					manutencao.setDataEntrada(tsEntrada.toLocalDateTime());
				}
				
				Timestamp tsConclusao = resultado.getTimestamp("data_conclusao");
				if (tsConclusao != null) {
					manutencao.setDataConclusao(tsConclusao.toLocalDateTime());
				}

				manutencoes.add(manutencao);
			}
		}catch (SQLException e) {
			throw new ManutencaoException("Erro ao listar manutenções!", e); 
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
			}catch (SQLException exception) {
				throw new ManutencaoException("Erro ao fechar conexão com o banco de dados", exception);
			}
		}
		
		return manutencoes;
	}
	
	public void concluirManutencao(int idManutencao, LocalDateTime dataConclusao) {
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "UPDATE manutencao SET status = ?, data_conclusao = ? WHERE idManutencao = ?";
			stmt = conn.prepareStatement(sql);
			stmt.setString(1, "Concluída");
			stmt.setTimestamp(2, Timestamp.valueOf(dataConclusao));
			stmt.setInt(3, idManutencao);
			stmt.executeUpdate();
		}catch (Exception e) {
			throw new ManutencaoException("Erro ao atualizar status da manutencão!");
		}finally {
			try {
				if (stmt != null) {
					stmt.close();
				}
				if (conn != null) {
					conn.close();
				}
			}catch (SQLException exception) {
				throw new ManutencaoException("Erri ao fechar conexão com o banco de dados.");
			}
		}
	}
	
}
































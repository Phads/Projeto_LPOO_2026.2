package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import data.ConexaoBanco;
import exception.VisaoGeralException;
import model.AtividadeRecente;
import model.ResumoVisaoGeral;

public class VisaoGeralRepository {
	
	public ResumoVisaoGeral buscarResumo() { 
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultado = null;
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "SELECT "
					+ "(SELECT COUNT(*) FROM chaves WHERE Status = 'Ocupada') AS salasOcupadas, "
					+ "(SELECT COUNT(*) FROM chaves) AS totalSalas, "
					+ "(SELECT COUNT(*) FROM viaturas WHERE Status = 'Em Rota') AS viaturasEmRota, "
					+ "(SELECT COUNT(*) FROM viaturas) AS totalViaturas, "
					+ "(SELECT COUNT(*) FROM visitas WHERE Hora_saida IS NULL) AS pessoasNoPredio";
			stmt = conn.prepareStatement(sql);
			resultado = stmt.executeQuery();
			
			if(resultado.next()) {
				return mapearResumo(resultado);
			}
			return new ResumoVisaoGeral(0,0,0,0,0);
		} catch (Exception e) {
			throw new VisaoGeralException("Erro ao carregar resumo da visão geral!", e);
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
				throw new VisaoGeralException("Erro ao fechar conexão com o banco de dados.");
			}
		}
		
	}
	
	private ResumoVisaoGeral mapearResumo(ResultSet resultado) throws SQLException{
		return new ResumoVisaoGeral(
					resultado.getInt("salasOcupadas"),
					resultado.getInt("totalSalas"),
					resultado.getInt("viaturasEmRota"),
					resultado.getInt("totalViaturas"),
					resultado.getInt("pessoasNoPredio")
				);
		
	}
	
	public List<AtividadeRecente> listarAtividadesRecentes() {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultado = null;
		List<AtividadeRecente> atividades = new ArrayList<>();
		
		try {
			conn = ConexaoBanco.getConnection();
			String sql = "SELECT Hora_entrada AS dataHora, "
					+ "CONCAT('Entrada de Visitante: ', Nome) AS descricao "
					+ "FROM visitas "
					+ "UNION ALL "
					+ "SELECT Hora_saida AS dataHora, "
					+ "CONCAT('Saída de Visitante: ', Nome) AS descricao "
					+ "FROM visitas WHERE Hora_saida IS NOT NULL "
					+ "UNION ALL "
					+ "SELECT sc.Hora_retirada AS dataHora, "
					+ "CONCAT('Chave Retirada: ', c.Sala, ' (Resp: ', u.Nome, ')') AS descricao "
					+ "FROM solicitacao_chave sc "
					+ "JOIN chaves c ON sc.idChaves = c.idChaves "
					+ "JOIN usuarios u ON sc.idUsuario = u.idUsuario "
					+ "UNION ALL "
					+ "SELECT sv.Hora_retirada AS dataHora, "
					+ "CONCAT('Saída de Viatura: ', v.Veiculo, ' - ', v.Placa, ' (Resp: ', u.Nome, ')') AS descricao "
					+ "FROM solicitacao_viatura sv "
					+ "JOIN viaturas v ON sv.fk_solic_Viatura = v.IdViatura "
					+ "JOIN usuarios u ON sv.fk_solic_Usuario = u.idUsuario "
					+ "UNION ALL "
					+ "SELECT sv.Hora_devolucao AS dataHora, "
					+ "CONCAT('Retorno de Viatura: ', v.Veiculo, ' - ', v.Placa, ' (Resp: ', u.Nome, ')') AS descricao "
					+ "FROM solicitacao_viatura sv "
					+ "JOIN viaturas v ON sv.fk_solic_Viatura = v.IdViatura "
					+ "JOIN usuarios u ON sv.fk_solic_Usuario = u.idUsuario "
					+ "WHERE sv.Hora_devolucao IS NOT NULL "
					+ "ORDER BY dataHora DESC "
					+ "LIMIT 30";
			
			stmt = conn.prepareStatement(sql);
			resultado = stmt.executeQuery();
			while (resultado.next()) {
				atividades.add(mapearAtividade(resultado));
			}
			return atividades;
		}catch (Exception e) {
			throw new VisaoGeralException("Erro ao listar atividades recentes!", e);
		}finally {
			try {
				if (resultado != null) {
					resultado.close();
				}
				if (conn != null) {
					conn.close();
				}
				if(stmt != null) {
					stmt.close();
				}
			}catch (SQLException exception) {
				throw new VisaoGeralException("Erro ao fechar conexão com o banco de dados.");
			}
		}
	}
	
	private AtividadeRecente mapearAtividade(ResultSet resultado) throws SQLException {
		Timestamp ts = resultado.getTimestamp("dataHora");
		java.time.LocalDateTime dataHora = (ts != null) ? ts.toLocalDateTime() : null;
		String descricao = resultado.getString("descricao");
		return new AtividadeRecente(dataHora, descricao);
	}
		
}

























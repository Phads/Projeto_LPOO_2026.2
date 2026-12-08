package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import data.ConexaoBanco;
import exception.VisaoGeralException;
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
		
}

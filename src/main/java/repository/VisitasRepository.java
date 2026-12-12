package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import data.ConexaoBanco;

public class VisitasRepository {

	public String[] BuscarDadosPorPlaca(String Placa) throws SQLException {
		String sql = "SELECT Nome, Veiculo, Documento, Tipo FROM visitas WHERE Placa = ? "
				+ "ORDER BY idVisitas DESC LIMIT 1";
		try (Connection conn = ConexaoBanco.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, Placa);
			try (ResultSet Resultado = stmt.executeQuery()) {
				if (Resultado.next()) {
					return new String[] { Resultado.getString("Nome"), Resultado.getString("Veiculo"),
							Resultado.getString("Documento"), Resultado.getString("Tipo") };
				}
			}
		}

		return null;
	}

	public String BuscaNomePorDocumento(String Documento) throws SQLException {
		String sql = "SELECT Nome FROM visitas WHERE "
				+ "REPLACE(REPLACE(REPLACE(REPLACE(Documento, '.', ''), '-', ''), '/', ''), ' ', '') = ? "
				+ "ORDER BY idVisitas DESC LIMIT 1";
		try (Connection conn = ConexaoBanco.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, Documento);
			try (ResultSet Resultado = stmt.executeQuery()) {
				if (Resultado.next()) {
					return Resultado.getString("Nome");
				}
			}
		}

		return null;
	}
}

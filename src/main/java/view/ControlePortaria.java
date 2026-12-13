package view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import data.ConexaoBanco;
import controller.UsuarioController;
import model.Usuario;

public class ControlePortaria {

	private JTextField RegistrarNomeText;
	private JTextField RegistrarPlacaText;
	private JTextField RegistrarVeiculoText;
	private JTextField RegistrarDocumentoText;
	private JTextField RegistrarDestinoText;
	private JComboBox<String> TiposComboBox;
	private TabelaPortaria TabelaPortaria;
	private JPanel Janela;

	public ControlePortaria(JTextField Nome, JTextField Placa, JTextField Veiculo, JTextField Documento,
			JTextField Destino, JComboBox<String> Tipo, TabelaPortaria Tabela, JPanel Janela) {
		RegistrarNomeText = Nome;
		RegistrarPlacaText = Placa;
		RegistrarVeiculoText = Veiculo;
		RegistrarDocumentoText = Documento;
		RegistrarDestinoText = Destino;
		TiposComboBox = Tipo;
		TabelaPortaria = Tabela;
		this.Janela = Janela;
	}

	private String TextoDeExibicao(String Texto) {
		String[] Palavras = Texto.toLowerCase().split(" ");
		StringBuilder Resultado = new StringBuilder();
		for (String Palavra : Palavras) {
			if (Palavra.isEmpty()) {
				continue;
			}
			if (Resultado.length() > 0) {
				Resultado.append(" ");
			}
			Resultado.append(Palavra.substring(0, 1).toUpperCase()).append(Palavra.substring(1));
		}
		return Resultado.toString();
	}

	public void RegistrarEntrada() {

		String NomeTabela = RegistrarNomeText.getText().trim().replaceAll("\\s+", " ");
		String Nome = NomeTabela.toUpperCase();
		if (Nome.isEmpty()) {
			JOptionPane.showMessageDialog(Janela, "O item 'Nome' está em branco.");
			return;
		}
		if (!Nome.matches("[\\p{L}\\p{M} '-']+")) {
			JOptionPane.showMessageDialog(Janela, "Nome inválido. Verifique os caracteres digitados.");
			return;
		}
		String Placa = RegistrarPlacaText.getText().trim().replaceAll("\\s+", " ").toUpperCase();
		if (Placa.isEmpty()) {
			JOptionPane.showMessageDialog(Janela, "O item 'Placa' está em branco.");
			return;
		}
		if (!Placa.matches("^[A-Z]{3}-?[0-9]{4}$|^[A-Z]{3}[0-9][A-Z][0-9]{2}$")) {
			JOptionPane.showMessageDialog(Janela, "Formato de placa inválido.");
			return;
		}
		String VeiculoTabela = RegistrarVeiculoText.getText().trim().replaceAll("\\s+", " ");
		String Veiculo = VeiculoTabela.toUpperCase();
		if (Veiculo.isEmpty()) {
			JOptionPane.showMessageDialog(Janela, "O item 'Veículo' está em branco.");
			return;
		}
		if (!Veiculo.matches("[\\p{L}\\p{M}0-9 .,'’()/-]+")) {
			JOptionPane.showMessageDialog(Janela, "Veículo inválido. Verifique os caracteres digitados.");
			return;
		}
		String Documento = RegistrarDocumentoText.getText().trim().replaceAll("\\s+", " ").toUpperCase();
		if (Documento.isEmpty()) {
			JOptionPane.showMessageDialog(Janela, "O item 'Documento' está em branco.");
			return;
		}
		String DocumentoValido = Documento.replaceAll("[.\\-/\\s]", "");
		if (!DocumentoValido.matches("[0-9]{11}|[0-9]{7,9}X?")) {
			JOptionPane.showMessageDialog(Janela, "Documento inválido. Imforme um CPF ou RG válido.");
			return;
		}
		String DestinoTabela = RegistrarDestinoText.getText().trim().replaceAll("\\s+", " ");
		String Destino = DestinoTabela.toUpperCase();
		if (Destino.isEmpty()) {
			JOptionPane.showMessageDialog(Janela, "O item 'Destino' está em branco.");
			return;
		}
		if (!Destino.matches("[\\p{L}\\p{M}0-9 .,'’()/-]+")) {
			JOptionPane.showMessageDialog(Janela, "Destino inválido. Verifique os caracteres digitados.");
			return;
		}
		String VeiculoPlaca = TextoDeExibicao(VeiculoTabela) + ": " + Placa;
		String Tipo = (String) TiposComboBox.getSelectedItem();
		LocalDateTime Agora = LocalDateTime.now();
		String HoraEntrada = Agora.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		int IDVisita;
		Usuario UsuarioLogado = UsuarioController.getUsuarioLogado();
		if (UsuarioLogado == null || UsuarioLogado.getIdUsuario() <= 0) {
			JOptionPane.showMessageDialog(Janela, "Não foi possível identificar o usuário responsável pelo registro.");
			return;
		}
		try {
			String sql = "INSERT INTO visitas "
					+ "(Nome, Placa, Veiculo, Documento, Tipo, Destino, Hora_entrada, fk_usuario) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
			try (Connection conexao = ConexaoBanco.getConnection();
					PreparedStatement comando = conexao.prepareStatement(sql,
							PreparedStatement.RETURN_GENERATED_KEYS)) {
				comando.setString(1, Nome);
				comando.setString(2, Placa);
				comando.setString(3, Veiculo);
				comando.setString(4, Documento);
				comando.setString(5, Tipo);
				comando.setString(6, Destino);
				comando.setTimestamp(7, java.sql.Timestamp.valueOf(Agora));
				comando.setInt(8, UsuarioLogado.getIdUsuario());
				comando.executeUpdate();

				try (java.sql.ResultSet resultado = comando.getGeneratedKeys()) {
					if (resultado.next()) {
						IDVisita = resultado.getInt(1);
					} else {
						throw new SQLException("Não foi possível recuperar o ID da visita.");
					}
				}
			}
		} catch (SQLException erro) {
			JOptionPane.showMessageDialog(Janela, "Erro ao salvar registro: " + erro.getMessage());
			return;
		}
		DefaultTableModel Modelo = (DefaultTableModel) TabelaPortaria.getTabelaRegistrosPortariaTable().getModel();
		Modelo.addRow(new Object[] { TextoDeExibicao(NomeTabela), VeiculoPlaca, Tipo, Documento,
				TextoDeExibicao(DestinoTabela), HoraEntrada, "", "Pendente", IDVisita });
		RegistrarNomeText.setText("");
		RegistrarPlacaText.setText("");
		RegistrarVeiculoText.setText("");
		RegistrarDocumentoText.setText("");
		RegistrarDestinoText.setText("");
		JOptionPane.showMessageDialog(Janela, "Registro confirmado");

	}

}
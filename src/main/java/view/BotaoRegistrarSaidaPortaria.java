package view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import data.ConexaoBanco;

public class BotaoRegistrarSaidaPortaria extends AbstractCellEditor implements TableCellRenderer, TableCellEditor {
	
	private static final long serialVersionUID = 1L;
	private JButton RegistrarSaidaButton;
	private JLabel RegistroSaidaLabel;
	private int LinhaSelecionada;
	private JTable TabelaRegistrosTable;
	private String EstadoAcao;
	
	public BotaoRegistrarSaidaPortaria() {
		RegistrarSaidaButton = new JButton("Registrar saída");
		RegistroSaidaLabel = new JLabel("Saída registrada");
		RegistrarSaidaButton.addActionListener(e -> {
			int Confirmacao = JOptionPane.showConfirmDialog(null, "Confirmar registro de saída", "Confirmar saída", JOptionPane.YES_NO_OPTION);
			if (Confirmacao == JOptionPane.YES_OPTION) {
				DefaultTableModel Modelo = (DefaultTableModel)TabelaRegistrosTable.getModel();
				int IdVisita = (int)Modelo.getValueAt(LinhaSelecionada, 8);
				LocalDateTime Agora = LocalDateTime.now();
				String HoraSaida = Agora.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
				
				try {
					String sql = "UPDATE visitas SET Hora_saida = ? WHERE idVisitas = ?";
					Connection conexao = ConexaoBanco.getConnection();
					PreparedStatement comando = conexao.prepareStatement(sql);
					comando.setTimestamp(1, java.sql.Timestamp.valueOf(Agora));
					comando.setInt(2, IdVisita);
					int Resultado = comando.executeUpdate();
					comando.close();
					conexao.close();
					
					if (Resultado > 0) {
						Modelo.setValueAt(HoraSaida, LinhaSelecionada, 6);
						Modelo.setValueAt("Saída registrada", LinhaSelecionada, 7);
						EstadoAcao = "Saída registrada";
					} else {
						JOptionPane.showMessageDialog(null, "Registro não encontrado no banco de dados.");
					}
					
				} catch (SQLException erro) {
					JOptionPane.showMessageDialog(null, "Erro ao registrar saída: " + erro.getMessage());
				}
			} 
			fireEditingStopped();
		});
	}

	@Override
	public Object getCellEditorValue() {
		return EstadoAcao;
	}

	@Override
	public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
		TabelaRegistrosTable = table;
		LinhaSelecionada = row;
		String EditorComponentAcao = value.toString();
		EstadoAcao = EditorComponentAcao;
		if (EditorComponentAcao.equals("Pendente")) {
			return RegistrarSaidaButton;
		} else {
			return RegistroSaidaLabel;
		}
	}

	@Override
	public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
			int row, int column) {
		String RendererComponentAcao = (value == null) ? "Pendente" : value.toString();
		if (RendererComponentAcao.equals("Pendente")) {
			return RegistrarSaidaButton;
		} else {
			return RegistroSaidaLabel;
		}
	}
	
}
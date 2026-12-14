package view;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.SystemColor;

public class TabelaPortaria {

	private JTable TabelaRegistrosPortariaTable;
	private JScrollPane TabelaPortariaScrollPane;

	public TabelaPortaria() {

		TabelaPortariaScrollPane = new JScrollPane();
		TabelaPortariaScrollPane.setBounds(10, 264, 1250, 294);
		TabelaRegistrosPortariaTable = new JTable();
		TabelaRegistrosPortariaTable.setFont(new Font("Arial", Font.PLAIN, 12));
		TabelaRegistrosPortariaTable.setBackground(SystemColor.control);
		TabelaRegistrosPortariaTable.setModel(new DefaultTableModel(
			    new Object[][] {},
			    new String[] {
			        "Nome/Empresa",
			        "Veículo/Placa",
			        "Tipo",
			        "Documento",
			        "Destino",
			        "Hora entrada",
			        "Hora saída",
			        "Ação",
			        "ID"
			    }
			) {
			    /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
			    public boolean isCellEditable(int row, int column) {
			        return column == 7;
			    }
			});

		TabelaPortariaScrollPane.setViewportView(TabelaRegistrosPortariaTable);
		TabelaRegistrosPortariaTable.getColumnModel().getColumn(7).setCellRenderer(new BotaoRegistrarSaidaPortaria());
		TabelaRegistrosPortariaTable.getColumnModel().getColumn(7).setCellEditor(new BotaoRegistrarSaidaPortaria());
		TabelaRegistrosPortariaTable.removeColumn(TabelaRegistrosPortariaTable.getColumnModel().getColumn(8));
	}

	public JScrollPane getTabelaPortariaScrollPane() {
		return TabelaPortariaScrollPane;
	}

	public JTable getTabelaRegistrosPortariaTable() {
		return TabelaRegistrosPortariaTable;
	}
}
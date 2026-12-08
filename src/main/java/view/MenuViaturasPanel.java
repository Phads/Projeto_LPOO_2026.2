package view;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;

import javax.swing.JPanel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import controller.UsuarioController;
import controller.ViaturaController;
import exception.ViaturaException;
import model.Usuario;
import model.Viatura;

import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.LayoutStyle.ComponentPlacement;

public class MenuViaturasPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private ViaturaController controller = new ViaturaController();
	private JTable table;
	private JLabel lblMotoristaLogado;
	
	public MenuViaturasPanel() {

		setBackground(new Color(227, 227, 227));

		JButton btnReportar = new JButton("Cadastrar Manutenção");
		btnReportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = table.getSelectedRow();
				
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(MenuViaturasPanel.this, "Selecione uma viatura na tabela primeiro!");
		            return;
				}
				
				String status = table.getValueAt(linhaSelecionada, 2).toString();
				if (status.equalsIgnoreCase("Manutenção")) {
					JOptionPane.showMessageDialog(MenuViaturasPanel.this, "Essa viatura já esta em manutenção!");
		            return;
				}
				
				Container parent = MenuViaturasPanel.this.getParent();
		        if (parent != null && parent.getLayout() instanceof CardLayout) {
		            CardLayout cl = (CardLayout) parent.getLayout();
		            cl.show(parent, "name_ManutençãoFrotaPanel");
		        }
			}
		});
		btnReportar.setFont(new Font("Arial", Font.PLAIN, 14));

		JButton btnPDF = new JButton("Relatório de Frota (PDF)");
		btnPDF.setFont(new Font("Arial", Font.PLAIN, 14));

		JScrollPane scrollPane = new JScrollPane();

		table = new JTable();
		table.setForeground(new Color(0, 0, 0));
		table.setBackground(SystemColor.control);

		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"Toyota Hillux", "Na base", "ABC-1234", "-", "-", "-", "Saida"},
				{"Fiat Toro", "Em rota", "ABC-5678", "Motorista Logado", "Externo", "20:13", "Retorno"},
				{"Van Renault", "Manuten\u00E7\u00E3o", "DCV-3333", "-", "Oficina Central", "Ontem", "Bloqueado"},
			},
			new String[] {
				"Veiculo", "Placa", "Status", "Motorista", "Destino", "Sa\u00EDda", "A\u00E7\u00E3o"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getColumnModel().getColumn(0).setResizable(false);
		table.getColumnModel().getColumn(0).setPreferredWidth(285);
		table.getColumnModel().getColumn(1).setResizable(false);
		table.getColumnModel().getColumn(1).setPreferredWidth(175);
		table.getColumnModel().getColumn(2).setResizable(false);
		table.getColumnModel().getColumn(2).setPreferredWidth(210);
		table.getColumnModel().getColumn(3).setResizable(false);
		table.getColumnModel().getColumn(3).setPreferredWidth(160);
		table.getColumnModel().getColumn(4).setResizable(false);
		table.getColumnModel().getColumn(4).setPreferredWidth(100);
		table.getColumnModel().getColumn(5).setResizable(false);
		table.getColumnModel().getColumn(6).setResizable(false);

		table.setFont(new Font("Arial", Font.PLAIN, 15));
		table.setRowHeight(32);
		table.setGridColor(new Color(215, 215, 215));
		table.setSelectionBackground(new Color(0, 128, 255));
		table.setSelectionForeground(Color.WHITE);
		table.setFillsViewportHeight(true);

		table.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 15));
		table.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 40));
		table.getTableHeader().setReorderingAllowed(false);

		scrollPane.setViewportView(table);
		
		JLabel txtTituloTelaViatura = new JLabel("Controle de Viaturas");
		txtTituloTelaViatura.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		Usuario logado = UsuarioController.getUsuarioLogado();
		
		lblMotoristaLogado= new JLabel("");
		lblMotoristaLogado.setFont(new Font("Tahoma", Font.PLAIN, 13));
	
		if (logado != null && "Motorista".equalsIgnoreCase(logado.getRole())) {
			lblMotoristaLogado.setText("Logado: " + (logado == null ? "ninguém" : logado.getNome() + " - " + logado.getRole()));
		}
		
		GroupLayout gl_panel = new GroupLayout(this);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(12)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(btnReportar, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
							.addGap(8)
							.addComponent(btnPDF, GroupLayout.PREFERRED_SIZE, 262, GroupLayout.PREFERRED_SIZE))
						.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 1084, Short.MAX_VALUE))
					.addGap(12))
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(txtTituloTelaViatura, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(969, Short.MAX_VALUE))
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblMotoristaLogado, GroupLayout.PREFERRED_SIZE, 560, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(538, Short.MAX_VALUE))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addComponent(txtTituloTelaViatura)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(lblMotoristaLogado, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
					.addGap(3)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnReportar, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnPDF, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE))
					.addGap(12)
					.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 357, Short.MAX_VALUE)
					.addGap(12))
		);

		setLayout(gl_panel);

		addComponentListener(new ComponentAdapter() {
			public void componentShown(ComponentEvent e) {
				carregarTabela();
				atualizarMotoristaLogado();
			}
		});

		carregarTabela();
	}

	public void carregarTabela() {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.setRowCount(0);

		try {
			List<Viatura> lista = controller.listarViaturas();
			for (Viatura viatura : lista) {
				String acao = definirAcao(viatura.getStatus());
				model.addRow(new Object[] { viatura.getVeiculo(), viatura.getPlaca(), viatura.getStatus(), "-", "-",
						"-", acao });
			}
		} catch (ViaturaException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private String definirAcao(String status) {
		if (status == null) {
			return "-";
		}
		if (status.equalsIgnoreCase("Na base")) {
			return "Saída";
		}
		if (status.equalsIgnoreCase("Em rota")) {
			return "Retorno";
		}
		if (status.equalsIgnoreCase("Manutenção")) {
			return "Bloqueado";
		}
		return "-";
	}
	
	private void atualizarMotoristaLogado() {
		Usuario logado = UsuarioController.getUsuarioLogado();
		if (logado != null && "Motorista".equalsIgnoreCase(logado.getRole())) {
			lblMotoristaLogado.setText("Motorista: " + logado.getNome() + ") - Selecione uma viatura");
		} else if ("Admin".equalsIgnoreCase(logado.getRole())) {
			lblMotoristaLogado.setText("Admin: " + logado.getNome() + " - Selecione uma viatura");
		} else {
			lblMotoristaLogado.setText("");
		}
	}
}

package view;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;

import javax.swing.JPanel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import controller.UsuarioController;
import controller.ViaturaController;
import exception.ViaturaException;
import model.Usuario;
import model.Viatura;
import relatorio.RelatorioViaturas;

import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.time.format.DateTimeFormatter;
import javax.swing.AbstractCellEditor;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.Cursor;

public class MenuViaturasPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private ViaturaController controller = new ViaturaController();
	private JTable table;
	private JLabel lblMotoristaLogado;

	public MenuViaturasPanel() {

		setBackground(new Color(227, 227, 227));

		JButton btnReportar = new JButton("Cadastrar Manutenção");
		btnReportar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnReportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = table.getSelectedRow();
				
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(MenuViaturasPanel.this, "Selecione uma viatura na tabela primeiro!");
		            return;
				}
				
				String status = table.getValueAt(linhaSelecionada, 3).toString();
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
		btnPDF.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnPDF.setFont(new Font("Arial", Font.PLAIN, 14));
		 btnPDF.addActionListener(e -> {
	            JFileChooser seletor = new JFileChooser();
	            seletor.setDialogTitle("Salvar relatório PDF");
	            seletor.setSelectedFile(new java.io.File("Relatorio_Viaturas.pdf"));

	           int opcao = seletor.showSaveDialog(this);
	            if (opcao == JFileChooser.APPROVE_OPTION) {
	                String caminho = seletor.getSelectedFile().getAbsolutePath();
	                if (!caminho.toLowerCase().endsWith(".pdf")) {
	                    caminho += ".pdf";
	                }
	                try {
	                    List<Viatura> solicitacoes = controller.listarViaturas();
	                    RelatorioViaturas.gerarPDF(solicitacoes, caminho);
	                    JOptionPane.showMessageDialog(this, "Relatório PDF gerado com sucesso!");
	                } catch (Exception ex) {
	                    JOptionPane.showMessageDialog(this,"Erro ao gerar relatório: " + ex.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
	                }
	            }
	        });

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
					"ID Viatura", "Veiculo", "Placa", "Status", "Motorista", "ID Motorista", "Destino", "Saída", "Ação"
			}
		) {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			
			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 8;
			}
		});
		ocultarColuna(0);
		ocultarColuna(5);

		table.getColumnModel().getColumn(1).setPreferredWidth(250);
		table.getColumnModel().getColumn(2).setPreferredWidth(150);
		table.getColumnModel().getColumn(3).setPreferredWidth(150);
		table.getColumnModel().getColumn(4).setPreferredWidth(180);
		table.getColumnModel().getColumn(6).setPreferredWidth(120);
		table.getColumnModel().getColumn(7).setPreferredWidth(100);
		table.getColumnModel().getColumn(8).setPreferredWidth(110);

		table.getColumnModel().getColumn(8).setCellRenderer(new BotaoRenderer());
		table.getColumnModel().getColumn(8).setCellEditor(new BotaoEditor());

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
		DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

		try {
			List<Viatura> lista = controller.listarViaturas();
			for (Viatura viatura : lista) {
				String status = viatura.getStatus();
				String motorista = "-";
				String destino = "-";
				String horaSaida = "-";

				if ("Em Rota".equalsIgnoreCase(status)) {
					if (viatura.getNomeMotorista() != null) {
						motorista = viatura.getNomeMotorista();
					}
					if (viatura.getDestino() != null) {
						destino = viatura.getDestino();
					}
					if (viatura.getHoraSaida() != null) {
						horaSaida = viatura.getHoraSaida().format(formatoHora);
					}
				}
				String acao = definirAcao(viatura.getStatus());
				model.addRow(new Object[] { viatura.getIdViatura(), viatura.getVeiculo(), viatura.getPlaca(), status, motorista, viatura.getIdMotorista(), destino, horaSaida, acao });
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
			lblMotoristaLogado.setText("Motorista: " + logado.getNome() + " - Selecione uma viatura");
		} else if ("Admin".equalsIgnoreCase(logado.getRole())) {
			lblMotoristaLogado.setText("Admin: " + logado.getNome() + " - Selecione uma viatura");
		} else {
			lblMotoristaLogado.setText("");
		}
	}
	
	private void ocultarColuna(int indice) {
		TableColumn coluna = table.getColumnModel().getColumn(indice);
		coluna.setMinWidth(0);
		coluna.setMaxWidth(0);
		coluna.setPreferredWidth(0);
	}
	
	private void registrarSaida(int idViatura) {
		Usuario logado = UsuarioController.getUsuarioLogado();
		if (logado == null) {
			JOptionPane.showMessageDialog(this, "Nenhum usuário logado!");
			return;
		}

		String destino = JOptionPane.showInputDialog(
				this,
				"Motorista: " + logado.getNome() + "\nInforme o destino da viatura:",
				"Registrar Saída",
				JOptionPane.QUESTION_MESSAGE);

		if (destino == null) {
			return;
		}

		if (destino.trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Informe um destino para registrar a saída!", "Atenção",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			controller.registrarSaida(idViatura, logado.getIdUsuario(), destino.trim());
			JOptionPane.showMessageDialog(this, "Saída registrada com sucesso!");
			carregarTabela();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void registrarRetorno(int idViatura) {
		int opcao = JOptionPane.showConfirmDialog(
				this,
				"Confirmar RETORNO da viatura para a base?",
				"Registrar Retorno",
				JOptionPane.YES_NO_OPTION);

		if (opcao == JOptionPane.YES_OPTION) {
			try {
				controller.registrarRetorno(idViatura);
				JOptionPane.showMessageDialog(this, "Retorno registrado com sucesso!");
				carregarTabela();
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
	
	private JButton criarBotaoAcao(int linha) {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		int linhaModelo = table.convertRowIndexToModel(linha);
		String status = model.getValueAt(linhaModelo, 3).toString();
		Usuario logado = UsuarioController.getUsuarioLogado();
		JButton botao = new JButton();
		
		if ("Na Base".equalsIgnoreCase(status)) {
			botao.setText("Saída");
			botao.setEnabled(true);
		} else if ("Em Rota".equalsIgnoreCase(status)) {
			botao.setText("Retorno");
			int idMotorista = (int) model.getValueAt(linhaModelo, 5);
			boolean podeDevolver = logado != null && (idMotorista == logado.getIdUsuario() || "Admin".equalsIgnoreCase(logado.getRole()));
			botao.setEnabled(podeDevolver);
		} else {
			botao.setText("Bloqueado");
			botao.setEnabled(false);
		}
		return botao;
	}
	
	private class BotaoRenderer implements TableCellRenderer {
		@Override
		public Component getTableCellRendererComponent(JTable tabela, Object valor, boolean selecionado,
				boolean foco, int linha, int coluna) {
			return criarBotaoAcao(linha);
		}
	}
	
	private class BotaoEditor extends AbstractCellEditor implements TableCellEditor {
		private static final long serialVersionUID = 1L;
		private JButton botao;
		private int idViatura;
		private String status;

		public BotaoEditor() {
			botao = new JButton();
			botao.addActionListener(e -> {
				fireEditingStopped();
				if ("Na Base".equalsIgnoreCase(status)) {
					registrarSaida(idViatura);
				} else if ("Em Rota".equalsIgnoreCase(status)) {
					registrarRetorno(idViatura);
				}
			});
		}

		@Override
		public Component getTableCellEditorComponent(JTable tabela, Object valor, boolean selecionado,
				int linha, int coluna) {
			DefaultTableModel model = (DefaultTableModel) tabela.getModel();
			int linhaModelo = tabela.convertRowIndexToModel(linha);
			idViatura = (int) model.getValueAt(linhaModelo, 0);
			status = model.getValueAt(linhaModelo, 3).toString();

			JButton botaoConfigurado = criarBotaoAcao(linha);
			botao.setText(botaoConfigurado.getText());
			botao.setEnabled(botaoConfigurado.isEnabled());
			return botao;
		}

		@Override
		public Object getCellEditorValue() {
			return botao.getText();
		}
	}
}
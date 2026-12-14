package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

import controller.ManutencaoController;
import controller.ViaturaController;
import exception.ManutencaoException;
import model.Manutencao;
import model.Viatura;
import relatorio.RelatorioManutencao;

import java.awt.Font;
import java.awt.SystemColor;
import java.awt.Cursor;
import java.awt.Color;
import javax.swing.SwingConstants;

public class ManutencaoViaturasPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtOficina;
	private JTextField txtDescricao;
	private JTable table;
	private JComboBox<Viatura> cbViaturas;
	private JComboBox<String> cbTipo;
	private ManutencaoController manutencaoController = new ManutencaoController();
	private ViaturaController viaturaController = new ViaturaController();
	private List<Manutencao> listaManutencoes = new ArrayList<>();
	private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	/**
	 * Create the panel.
	 */
	public ManutencaoViaturasPanel() {
		setLayout(null);

		JLabel lblNewLabel = new JLabel("Registrar Viatura em Manutenção");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(10, 0, 826, 21);
		add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Viatuaras:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1.setBounds(10, 41, 67, 12);
		add(lblNewLabel_1);

		cbViaturas = new JComboBox<>();
		cbViaturas.setBounds(76, 38, 161, 25);
		add(cbViaturas);

		cbTipo = new JComboBox<>();
		cbTipo.setModel(new DefaultComboBoxModel<>(new String[] { "Preventiva", "Corretiva", "Sinistro", "Reparo" }));
		cbTipo.setBounds(76, 76, 161, 29);
		add(cbTipo);

		JLabel lblNewLabel_1_1 = new JLabel("Tipo:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1_1.setBounds(10, 83, 46, 12);
		add(lblNewLabel_1_1);

		JLabel lblNewLabel_2 = new JLabel("Nome da Oficina:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_2.setBounds(272, 43, 119, 12);
		add(lblNewLabel_2);

		txtOficina = new JTextField();
		txtOficina.setBounds(378, 37, 243, 26);
		add(txtOficina);
		txtOficina.setColumns(10);

		txtDescricao = new JTextField();
		txtDescricao.setBounds(378, 79, 243, 26);
		add(txtDescricao);
		txtDescricao.setColumns(10);

		JButton btnNewButton = new JButton("Enviar p/ Manutenção");
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Viatura viaturaSelecionada = (Viatura) cbViaturas.getSelectedItem();
					if (viaturaSelecionada == null || viaturaSelecionada.getPlaca() == null) {
					    JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this, "Selecione uma viatura válida.", "Aviso", JOptionPane.WARNING_MESSAGE);
					    return;
					}
					if (viaturaSelecionada.getStatus() == null) {
						JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this, "Selecine uma viatura com status válido.", "Aviso", JOptionPane.WARNING_MESSAGE);
					    return;
					}
					String tipo = cbTipo.getSelectedItem().toString();
					String oficina = txtOficina.getText();
					String descricao = txtDescricao.getText();

					manutencaoController.cadastrarManutencao(viaturaSelecionada, tipo, oficina, descricao);

					JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this, "Viatura enviada para manutenção!");
					txtOficina.setText("");
					txtDescricao.setText("");

					carregarViaturas();
					carregarTabela();
				} catch (ManutencaoException ex) {
					JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this, ex.getMessage(), "Atenção",
							JOptionPane.WARNING_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this, "Erro inesperado: " + ex.getMessage(),
							"Erro", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnNewButton.setBounds(647, 47, 192, 36);
		add(btnNewButton);

		JLabel lblNewLabel_3 = new JLabel("Motivo / Serviço:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_3.setBounds(272, 85, 105, 12);
		add(lblNewLabel_3);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 119, 1260, 460);
		add(scrollPane);

		table = new JTable();
		table.setBackground(SystemColor.control);
		table.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Viatura / Placa", "Tipo", "Oficina",
				"Descri\u00E7\u00E3o do Servi\u00E7o", "Data Entrada", "Data Conclus\u00E3o", "Status" }
				)
		{
		    /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		});
		scrollPane.setViewportView(table);

		JButton btnNewButton_2 = new JButton("Concluir Manutenção");
		btnNewButton_2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = table.getSelectedRow();
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this,
							"Selecione uma manutenção na tabela primeiro!");
					return;
				}

				Manutencao selecionada = listaManutencoes.get(linhaSelecionada);

				int confirmacao = JOptionPane.showConfirmDialog(ManutencaoViaturasPanel.this,
						"Deseja concluir a manutenção da viatura " + selecionada.getViatura().getVeiculo() + " ("
								+ selecionada.getViatura().getPlaca() + ")?",
						"Confirmar Conclusão", JOptionPane.YES_NO_OPTION);

				if (confirmacao == JOptionPane.YES_OPTION) {
					try {
						manutencaoController.concluirManutencao(selecionada);
						JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this,
								"Manutenção concluída! Viatura retornou para a base.");
						carregarViaturas();
						carregarTabela();
					} catch (ManutencaoException ex) {
						JOptionPane.showMessageDialog(ManutencaoViaturasPanel.this, ex.getMessage(), "Atenção",
								JOptionPane.WARNING_MESSAGE);
					}
				}

			}
		});
		btnNewButton_2.setBounds(877, 47, 192, 36);
		add(btnNewButton_2);

		JButton btnNewButton_2_1 = new JButton("Gerar Relatório");
		btnNewButton_2_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton_2_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton_2_1.addActionListener(e -> {
	            JFileChooser seletor = new JFileChooser();
	            seletor.setDialogTitle("Salvar relatório PDF");
	            seletor.setSelectedFile(new java.io.File("Relatorio_Manutencao.pdf"));

	           int opcao = seletor.showSaveDialog(this);
	            if (opcao == JFileChooser.APPROVE_OPTION) {
	                String caminho = seletor.getSelectedFile().getAbsolutePath();
	                if (!caminho.toLowerCase().endsWith(".pdf")) {
	                    caminho += ".pdf";
	                }
	                try {
	                	List<Manutencao> manutencoes = manutencaoController.listarManutencoes();
	                	RelatorioManutencao.gerarPDF(manutencoes, caminho);
	                    JOptionPane.showMessageDialog(this, "Relatório PDF gerado com sucesso!");
	                } catch (Exception ex) {
	                    JOptionPane.showMessageDialog(this,"Erro ao gerar relatório: " + ex.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
	                }
	            }
	        });
			
	
		btnNewButton_2_1.setBounds(1079, 47, 192, 36);
		add(btnNewButton_2_1);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 0, 0));
		panel.setBounds(856, 0, 3, 119);
		add(panel);
		
		JLabel lblNewLabel_4 = new JLabel("Concluir Manutenção Ou Gerar Relátorio");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_4.setBounds(877, 3, 393, 14);
		add(lblNewLabel_4);

		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				carregarViaturas();
				carregarTabela();
			}
		});

		carregarViaturas();
		carregarTabela();

	}

	private void carregarViaturas() {
		cbViaturas.removeAllItems();
		List<Viatura> viaturas = viaturaController.listarViaturas();
		
		if (viaturas == null || viaturas.isEmpty()) {
			Viatura placeholder  = new Viatura();
			placeholder.setPlaca("Nehuma viatura cadastrada");
			cbViaturas.addItem(placeholder);	
			cbViaturas.setEnabled(false);
			return;
		}
		
		Viatura selecione = new Viatura();
	    selecione.setVeiculo("Selecione uma viatura...");
	    cbViaturas.addItem(selecione);
		
		cbViaturas.setEnabled(true);
		for (Viatura v : viaturas) {
			cbViaturas.addItem(v);
		}
	}

	private void carregarTabela() {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.setRowCount(0);

		listaManutencoes = manutencaoController.listarManutencoes();

		for (Manutencao m : listaManutencoes) {
			String viaturaPlaca = m.getViatura().getVeiculo() + " - " + m.getViatura().getPlaca();
			String dataEntrada = m.getDataEntrada() != null ? m.getDataEntrada().format(formatter) : "-";
			String dataConclusao = m.getDataConclusao() != null ? m.getDataConclusao().format(formatter) : "-";

			model.addRow(new Object[] { viaturaPlaca, m.getTipo(), m.getOficina(), m.getDescricao(), dataEntrada,
					dataConclusao, m.getStatus() });
		}
	}
}

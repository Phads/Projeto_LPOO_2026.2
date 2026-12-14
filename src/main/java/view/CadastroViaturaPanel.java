package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.table.DefaultTableModel;

import controller.ViaturaController;
import exception.ViaturaException;
import model.Viatura;
import java.util.List;

public class CadastroViaturaPanel extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ViaturaController controller = new ViaturaController();
	private JTable table;
	private JTextField txtModelo;
	private JTextField txtPlaca;
	private JComboBox<String> cbStatus;
	private JButton btnSalvar;
	private JButton btnCancelar;
	private List<Viatura> listaViaturas;

	public CadastroViaturaPanel() {
		setBackground(new Color(227, 227, 227));
		setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
		setLayout(null);
		JLabel lblTitulo = new JLabel("Cadastro de Viaturas");
		lblTitulo.setBounds(10, 11, 199, 24);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(lblTitulo);
		JLabel lblModelo = new JLabel("Modelo do Veículo:");
		lblModelo.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblModelo.setBounds(10, 53, 109, 14);
		lblModelo.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(lblModelo);
		txtModelo = new JTextField();
		txtModelo.setBounds(129, 46, 199, 30);
		txtModelo.setFont(new Font("Arial", Font.PLAIN, 14));
		add(txtModelo);
		JLabel lblPlaca = new JLabel("Placa:");
		lblPlaca.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblPlaca.setBounds(350, 53, 52, 14);
		lblPlaca.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(lblPlaca);
		txtPlaca = new JTextField();
		txtPlaca.setBounds(412, 46, 217, 30);
		txtPlaca.setMaximumSize(new Dimension(400, 35));
		add(txtPlaca);
		JLabel lblStatus = new JLabel("Status Inicial:");
		lblStatus.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblStatus.setBounds(674, 54, 72, 14);
		lblStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(lblStatus);
		cbStatus = new JComboBox<>(new String[] { "Na Base", "Em Rota", "Manutenção" });
		cbStatus.setModel(new DefaultComboBoxModel(new String[] {"Na Base"}));
		cbStatus.setBounds(768, 46, 190, 30);
		cbStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(cbStatus);
		btnSalvar = new JButton("Salvar Viatura");
		btnSalvar.setBackground(new Color(15, 43, 105));
		btnSalvar.setForeground(Color.WHITE);
		JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
		painelBotoes.setBounds(10, 93, 948, 30);
		painelBotoes.setBackground(new Color(227, 227, 227));
		painelBotoes.add(btnSalvar);
		painelBotoes.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(painelBotoes);
		
		JButton btnEditarCadastroViatura = new JButton("Editar Viatura");
		btnEditarCadastroViatura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = table.getSelectedRow();
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(null,"Selecione uma viatura para editar.");
		            return;
				}
				
				try {
					int linhaModelo = table.convertRowIndexToModel(linhaSelecionada);
					Viatura viatura = listaViaturas.get(linhaModelo);
					FormEditarViaturaDialog dialogEditarViatura = new FormEditarViaturaDialog(viatura);
					dialogEditarViatura.setLocationRelativeTo(CadastroViaturaPanel.this);
					dialogEditarViatura.setVisible(true);
					carregarTabela();
				} catch (ViaturaException ex) {
					JOptionPane.showMessageDialog(CadastroViaturaPanel.this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		painelBotoes.add(btnEditarCadastroViatura);

		JButton btnExcluirCadastroViatura = new JButton("Excluir Viatura");
		btnExcluirCadastroViatura.setBackground(new Color(180, 35, 35));
		btnExcluirCadastroViatura.setForeground(Color.WHITE);
		btnExcluirCadastroViatura.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = table.getSelectedRow();
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(CadastroViaturaPanel.this, "Selecione uma viatura na tabela para excluir.");
					return;
				}

				int linhaModelo = table.convertRowIndexToModel(linhaSelecionada);
				Viatura viatura = listaViaturas.get(linhaModelo);

				int confirmacao = JOptionPane.showConfirmDialog(
						CadastroViaturaPanel.this,
						"Deseja realmente excluir a viatura " + viatura.getVeiculo() + " (Placa: " + viatura.getPlaca() + ")?",
						"Confirmar Exclusão",
						JOptionPane.YES_NO_OPTION
				);

				if (confirmacao == JOptionPane.YES_OPTION) {
					try {
						controller.excluirViatura(viatura.getIdViatura());
						JOptionPane.showMessageDialog(CadastroViaturaPanel.this, "Viatura excluída com sucesso!");
						carregarTabela();
					} catch (ViaturaException ex) {
						JOptionPane.showMessageDialog(CadastroViaturaPanel.this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});
		painelBotoes.add(btnExcluirCadastroViatura);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 134, 951, 435);
		add(scrollPane);

		table = new JTable();
		table.setBackground(SystemColor.control);
		table.setModel(
				new DefaultTableModel(new Object[][] {}, new String[] { "Modelo", "Placa", "Status" })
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
		btnSalvar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	String placa = txtPlaca.getText().trim().toUpperCase();
		    	String modelo = txtModelo.getText().trim();
		    	
		    	if (!placaValida(placa)) {
		    		JOptionPane.showMessageDialog(
		    				CadastroViaturaPanel.this,
		    				"Placa inválida use o padrão antigo (ABC-1234) ou Mercosul (ABC1D23).",
		    				"Placa inválida ",
		    				JOptionPane.WARNING_MESSAGE
		    		);
		    		txtPlaca.requestFocus();
		    		return;
		    	}
		    	
		        try {
		            Viatura viatura = new Viatura();
		            viatura.setVeiculo(modelo);
		            viatura.setPlaca(placa.replace("-", ""));
		            viatura.setStatus(cbStatus.getSelectedItem().toString());

		            controller.cadastrarViatura(viatura);

		            JOptionPane.showMessageDialog(CadastroViaturaPanel.this, "Viatura cadastrada com sucesso!");
		            LimparCampos();
		            carregarTabela();
		        } catch (ViaturaException ex) {
		            JOptionPane.showMessageDialog(CadastroViaturaPanel.this, ex.getMessage());
		        }
		    }
		});
		
		carregarTabela();
	}
	
	public String getVeiculo() {
		return txtModelo.getText().trim();
	}
	
	public String getPlaca() {
		return txtPlaca.getText().trim();
	}
	
	
	public String getStatus() {
		return cbStatus.getSelectedItem().toString();
	}
	
	public void LimparCampos() {
		txtModelo.setText("");
        txtPlaca.setText("");
        cbStatus.setSelectedIndex(0);
        txtModelo.requestFocus();
	}
	
	public void atualizarTabela(List<Viatura> viaturas) {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.setRowCount(0);
		
		for (Viatura viatura : viaturas) {
			model.addRow(new Object[] {
				viatura.getVeiculo(),
				viatura.getPlaca(),
				viatura.getStatus()
			});
		}
	}
	
	public void addSalvarListener(ActionListener listener) {
        btnSalvar.addActionListener(listener);
    }

    public void addCancelarListener(ActionListener listener) {
        btnCancelar.addActionListener(listener);
    }
    
    private void carregarTabela() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        listaViaturas = controller.listarViaturas();
        for (Viatura viaturas : listaViaturas) {
            model.addRow(new Object[] {
                viaturas.getVeiculo(),
                viaturas.getPlaca(),
                viaturas.getStatus()
            });
        }
    }
    
    private boolean placaValida (String placa) {
    	if (placa == null) {
    		return false;
    	}
    	String placaLimpa = placa.trim().toUpperCase();
    	return placaLimpa.matches("^([A-Z]{3}-?[0-9]{4}|[A-Z]{3}[0-9][A-Z][0-9]{2})$");
    }
}

package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import controller.ChaveController;
import exception.ChaveException;
import model.Chave;

import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.Font;

public class AdminRegistrarChavesPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField campoNomeChave;
	private JTable table;
    private ChaveController controller;
    private DefaultTableModel modelo;
    private JComboBox<String> comboBoxStatusChaves;
    private JComboBox<String> comboBoxSetor;

	/**
	 * Create the panel.
	 */
	public AdminRegistrarChavesPanel() {
		
		controller = new ChaveController();
		setLayout(null);
		
		JLabel lblTitulo = new JLabel("Cadastrar Nova Chave");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTitulo.setBounds(10, 11, 188, 14);
		add(lblTitulo);
		
		
		JLabel JLabelNomeChave = new JLabel("Nome da Chave:");
		JLabelNomeChave.setBounds(218, 36, 97, 14);
		add(JLabelNomeChave);
		
		campoNomeChave = new JTextField();
		campoNomeChave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JLabelNomeChave.getText();
			}
		});
		campoNomeChave.setToolTipText("");
		campoNomeChave.setColumns(10);
		campoNomeChave.setBounds(325, 33, 115, 20);
		add(campoNomeChave);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 125, 1003, 454);
		add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		 modelo = new DefaultTableModel(
		            new Object[][] {},
		            new String[] {
		                "ID",
		                "Nome Chave",
		                "Setor",
		                "Status no sistema"
		            }
		        ) {
		            private static final long serialVersionUID = 1L;
		            @Override
		            public boolean isCellEditable(int row, int column) {
		                return false;
		            }
		        };
		        table.setModel(modelo);
		        table.getColumnModel().getColumn(0).setMinWidth(0);
		        table.getColumnModel().getColumn(0).setMaxWidth(0);
		        table.getColumnModel().getColumn(0).setWidth(0);
		        table.getColumnModel().getColumn(0).setPreferredWidth(0);
		
		JLabel JLabelSetor_1 = new JLabel("Setor:");
		JLabelSetor_1.setBounds(480, 36, 51, 14);
		add(JLabelSetor_1);
		
		JLabel JLabelStatusNoSistema = new JLabel("Status:");
		JLabelStatusNoSistema.setBounds(677, 36, 51, 14);
		add(JLabelStatusNoSistema);
		
	     comboBoxStatusChaves = new JComboBox<>();
		comboBoxStatusChaves.setModel(new DefaultComboBoxModel<>(new String[] {"Disponivel", "Ocupado", "Inativo", "Perdido"}));
		comboBoxStatusChaves.setBounds(724, 32, 113, 22);
		add(comboBoxStatusChaves);
		
		comboBoxSetor = new JComboBox<>();
		comboBoxSetor.setModel(new DefaultComboBoxModel<>(new String[] {"Engenharia", "Tecnologia", "Monitoramento", "Estoque", "Sala de Reuniões", "Auditorio", "Gabinete"}));
		comboBoxSetor.setBounds(541, 32, 115, 22);
		add(comboBoxSetor);
		
		JButton btnEditarChave = new JButton("Editar Chave");
		btnEditarChave.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int linhaSelecionada = table.getSelectedRow();
		        if (linhaSelecionada == -1) {
		            JOptionPane.showMessageDialog(null,"Selecione uma chave para editar.");
		            return;
		        }
		        int idChave = Integer.parseInt(
		            table.getValueAt(linhaSelecionada, 0).toString()
		        );
		        try {
		            Chave chaveSelecionada = controller.buscarPorId(idChave);
		            if (chaveSelecionada != null) {
		                FormEditarInfoChavesDialog dialog = new FormEditarInfoChavesDialog(chaveSelecionada, controller);
		                dialog.setVisible(true);
		                carregarChaves();
		            }
		        } catch (Exception ex) {
		            JOptionPane.showMessageDialog(null,"Erro ao buscar chave: " + ex.getMessage());
		        }
		    }
		});
		
		btnEditarChave.setBounds(159, 78, 110, 23);
		add(btnEditarChave);
		
		JButton btnSalvarRegistro = new JButton("Salvar Registro");
		 btnSalvarRegistro.addActionListener(e -> cadastrarChave());
		 btnSalvarRegistro.setBounds(10, 78, 121, 23);
		add(btnSalvarRegistro);
		addComponentListener(new ComponentAdapter() {
		    @Override
		    public void componentShown(ComponentEvent e) {
		        carregarChaves();
		    }
		});
		
		
	}
	 private void cadastrarChave() {
	        try {
	            String sala = campoNomeChave.getText().trim();
	            String setor = comboBoxSetor.getSelectedItem().toString();
	            String status = comboBoxStatusChaves.getSelectedItem().toString();
	            if (sala.isEmpty()) {
	                JOptionPane.showMessageDialog(this,"Informe o nome da chave!");
	                return;
	            }
	            Chave chave = new Chave(sala, status);
	            chave.setSetor(setor);
	            controller.cadastrarChave(chave);
	            JOptionPane.showMessageDialog( this,"Chave cadastrada com sucesso!");
	            limparCampos();
	            carregarChaves();
	        } catch (ChaveException e) {
	            JOptionPane.showMessageDialog(this,e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
	        }
	    }
	 public void carregarChaves() {
	        try {
	            List<Chave> chaves = controller.listarTodas();
	            modelo.setRowCount(0);
	            for (Chave chave : chaves) {
	                Object[] dados = {
	                    chave.getId(),
	                    chave.getSala(),
	                    chave.getSetor(),
	                    chave.getStatus()
	                };
	                modelo.addRow(dados);
	            }
	        } catch (ChaveException e) {
	            JOptionPane.showMessageDialog(this,e.getMessage(), "Erro ao carregar chaves",JOptionPane.ERROR_MESSAGE);
	        }
	    }  
	 private void limparCampos() {
	        campoNomeChave.setText("");
	        comboBoxSetor.setSelectedIndex(0);
	        comboBoxStatusChaves.setSelectedItem("Disponivel");
	    }
}

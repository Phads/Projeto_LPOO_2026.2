package view;

import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.Graphics;

import javax.swing.JScrollPane;

import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import controller.UsuarioController;
import exception.UsuarioException;
import model.Manutencao;
import model.Usuario;
import relatorio.RelatorioManutencao;
import relatorio.RelatorioUsuarios;
import java.awt.Cursor;
import java.awt.Font;


public class AdminUsuariosPermi extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable tableUsuarios;
	private UsuarioController usuarioController = new UsuarioController();
	private DefaultTableModel modeloUsuarios;

	private Color corDeFundo = new Color(236, 233, 216);

	public AdminUsuariosPermi() {
		setPreferredSize(new Dimension(1280, 720));
		setBackground(corDeFundo); 
		setBorder(new EmptyBorder(10, 10, 10, 10));
		setLayout(null);

		JPanel panel = new JPanel();
		panel.setBounds(240, 58, 1030, 652);
		panel.setBackground(corDeFundo);
		add(panel);
		panel.setLayout(null);

		JPanel panel_1 = new JPanel(new BorderLayout(0, 0));
		panel_1.setBounds(10, 0, 1020, 31);
		panel.add(panel_1);

		JPanel panelEsquerda = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
		JButton button = new JButton("Novo Usuário");
		button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		button.addActionListener(new ActionListener() {
	public void actionPerformed(ActionEvent arg0) {
				FormCadastrarNovoUsuarioDialog dialogCadastrarUsuario = new FormCadastrarNovoUsuarioDialog();
				dialogCadastrarUsuario.setModal(true);
				dialogCadastrarUsuario.setLocationRelativeTo(AdminUsuariosPermi.this);
				dialogCadastrarUsuario.setVisible(true);
				listarUsuarios();
			}
		});
		panelEsquerda.add(button);
		JButton button_1 = new JButton("Editar");
		button_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		button_1.addActionListener(new ActionListener() {
	public void actionPerformed(ActionEvent arg0) {
				int linha = tableUsuarios.getSelectedRow();
		        if (linha == -1) {
           JOptionPane.showMessageDialog(AdminUsuariosPermi.this,"Selecione um usuário para editar.","Mensagem do Sistema",JOptionPane.INFORMATION_MESSAGE);
		            return;
		        }
		        try {
		            int linhaModelo = tableUsuarios.convertRowIndexToModel(linha);
		            int idUsuario = (int) modeloUsuarios.getValueAt(linhaModelo, 0);
		            Usuario usuario = usuarioController.buscarPorId(idUsuario);
		            if (usuario == null) {
		                JOptionPane.showMessageDialog(AdminUsuariosPermi.this, "Usuário não encontrado." );
		                return;
		            }
		        FormEditarUsuarioDialog dialogEditarUsuario =new FormEditarUsuarioDialog(usuario);
		            dialogEditarUsuario.setLocationRelativeTo(AdminUsuariosPermi.this);
		            dialogEditarUsuario.setVisible(true);
		            listarUsuarios();
		        } catch (UsuarioException e) {JOptionPane.showMessageDialog(AdminUsuariosPermi.this, e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
		        }				
			}
		});
		panelEsquerda.add(button_1);
		JButton btnExcluir = new JButton("Excluir"); 
		btnExcluir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panelEsquerda.add(btnExcluir);

		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linha = tableUsuarios.getSelectedRow();
		        if (linha == -1) {
		        JOptionPane.showMessageDialog( AdminUsuariosPermi.this,"Por favor, selecione um usuário na tabela para excluir.","Mensagem do Sistema",JOptionPane.INFORMATION_MESSAGE);
		            return;
		        }
		        try {
		            int linhaModelo = tableUsuarios.convertRowIndexToModel(linha);
		            int idUsuario = (int) modeloUsuarios.getValueAt(linhaModelo, 0);
		            ConfirmarExclusao dialogo = new ConfirmarExclusao();
		            dialogo.setLocationRelativeTo(AdminUsuariosPermi.this);
		            dialogo.setVisible(true);
		            if (dialogo.isConfirmado()) {
		                usuarioController.excluirUsuario(idUsuario);
		                listarUsuarios();
		           JOptionPane.showMessageDialog( AdminUsuariosPermi.this,"Usuário excluído com sucesso!","Mensagem do Sistema",JOptionPane.INFORMATION_MESSAGE
		                );
		            }

		        } catch (UsuarioException ex) {
		         JOptionPane.showMessageDialog(AdminUsuariosPermi.this,"Erro ao excluir usuário: " + ex.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
		        }				
			}
		});
		panel_1.add(panelEsquerda, BorderLayout.WEST);

		JPanel panelDireita = new JPanel();
		panelDireita.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));
		JButton btnGerarPDF = new JButton("Gerar PDF");
		btnGerarPDF.addActionListener(e -> {
            JFileChooser seletor = new JFileChooser();
            seletor.setDialogTitle("Salvar relatório PDF");
            seletor.setSelectedFile(new java.io.File("Relatorio_Usuario.pdf"));

           int opcao = seletor.showSaveDialog(this);
            if (opcao == JFileChooser.APPROVE_OPTION) {
                String caminho = seletor.getSelectedFile().getAbsolutePath();
                if (!caminho.toLowerCase().endsWith(".pdf")) {
                    caminho += ".pdf";
                }
                try {
                	  List<Usuario> usuarios = usuarioController.listarTodos();
                      RelatorioUsuarios.gerarPDF(usuarios, caminho);
                    JOptionPane.showMessageDialog(this, "Relatório PDF gerado com sucesso!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,"Erro ao gerar relatório: " + ex.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
                }
            }
        });

		panelDireita.add(btnGerarPDF);
		panel_1.add(panelDireita, BorderLayout.EAST);
		


		String[] colunas = { "ID", "Nome do Servidor", "Login", "Perfil de Acesso", "Status" };
	   
		modeloUsuarios = new DefaultTableModel(colunas, 0) {
		    private static final long serialVersionUID = 1L;

		    @Override
		    public boolean isCellEditable(int linha, int coluna) {
		        return false;
		    }
		};
		tableUsuarios = new JTable(modeloUsuarios);
		JScrollPane scrollPaneTabela = new JScrollPane(tableUsuarios);
		scrollPaneTabela.setBounds(10, 31, 1020, 620);
		scrollPaneTabela.getViewport().setBackground(Color.WHITE);
		panel.add(scrollPaneTabela);
		listarUsuarios();
		tableUsuarios.setRowHeight(30);
		tableUsuarios.setShowGrid(false);
		tableUsuarios.getColumnModel().getColumn(0).setMinWidth(0);
		tableUsuarios.getColumnModel().getColumn(0).setMaxWidth(0);
		tableUsuarios.getColumnModel().getColumn(0).setWidth(0);
		
		AdminRegistrarChavesPanel adminRegistrarChavesPanel = new AdminRegistrarChavesPanel();
		adminRegistrarChavesPanel.setBounds(0, 0, 1030, 652);
		panel.add(adminRegistrarChavesPanel);
		
		CadastroViaturaPanel cadastroViaturaPanel = new CadastroViaturaPanel();
		cadastroViaturaPanel.setBounds(0, 0, 1030, 651);
		panel.add(cadastroViaturaPanel);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBounds(10, 58, 220, 652);
		add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Configurações");
		lblNewLabel.setBounds(10, 5, 200, 13);
		panel_2.add(lblNewLabel);
		
		JButton Button_usuariosPermissoes = new JButton("Usuários e permissões");
		Button_usuariosPermissoes.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Button_usuariosPermissoes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		Button_usuariosPermissoes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				adminRegistrarChavesPanel.setVisible(false);
		        cadastroViaturaPanel.setVisible(false);
		        panel_1.setVisible(true);
		        scrollPaneTabela.setVisible(true);
		        panel.revalidate();
		        panel.repaint();
			}
		});
		Button_usuariosPermissoes.setBounds(10, 28, 200, 34);
		panel_2.add(Button_usuariosPermissoes);
		
		JButton btnNewButton_7 = new JButton("Cadastro de Chaves");
		btnNewButton_7.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton_7.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel_1.setVisible(false);
		        scrollPaneTabela.setVisible(false);
		        cadastroViaturaPanel.setVisible(false);
		        adminRegistrarChavesPanel.setVisible(true);
		        panel.revalidate();
		        panel.repaint();
			}
		});
		btnNewButton_7.setBounds(10, 79, 200, 34);
		panel_2.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("Cadastro de Viaturas");
		btnNewButton_8.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton_8.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel_1.setVisible(false);
		        scrollPaneTabela.setVisible(false);
		        adminRegistrarChavesPanel.setVisible(false);
		        cadastroViaturaPanel.setVisible(true);
		        panel.revalidate();
		        panel.repaint();
			}
		});
		btnNewButton_8.setBounds(10, 129, 200, 34);
		panel_2.add(btnNewButton_8);
		tableUsuarios.getTableHeader().setReorderingAllowed(false);
		tableUsuarios.getTableHeader().setPreferredSize(new Dimension(0, 32));

		DefaultTableCellRenderer cabecalho = new DefaultTableCellRenderer();
		cabecalho.setBackground(new Color(245, 245, 245));
		cabecalho.setHorizontalAlignment(JLabel.LEFT);
		cabecalho.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(200, 200, 200)), new EmptyBorder(0, 10, 0, 10)));
		for (int i = 0; i < tableUsuarios.getColumnCount(); i++) {
			tableUsuarios.getColumnModel().getColumn(i).setHeaderRenderer(cabecalho);
		}
		
		adminRegistrarChavesPanel.setVisible(false);
		cadastroViaturaPanel.setVisible(false);
		panel_1.setVisible(true);
		scrollPaneTabela.setVisible(true);
	}

	
	private void listarUsuarios() {
	    try {
	        modeloUsuarios.setRowCount(0);
	        List<Usuario> usuarios = usuarioController.listarTodos();
	        for (Usuario usuario : usuarios) {
	            Object[] linha = {
	                usuario.getIdUsuario(),	
	                usuario.getNome(),
	                usuario.getLogin(),
	                usuario.getRole(),
	                usuario.getStatus()
	            };
              modeloUsuarios.addRow(linha);
	        }
	    } catch (UsuarioException e) {
	        JOptionPane.showMessageDialog(this,"Erro ao listar usuários: " + e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
	    }
	}
	private class IconeColchete implements Icon {
		private String texto;
		
		public IconeColchete(String texto) {
			this.texto = texto;
		}
		
		public int getIconWidth() {
			return 22;
		}
		
		public int getIconHeight() {
			return 16;
		}
		
		public void paintIcon(Component c, Graphics g, int x, int y) {
			g.setColor(Color.BLACK);
			g.setFont(c.getFont());
			g.drawString(texto, x, y + g.getFontMetrics().getAscent());
			
		}
	}
}
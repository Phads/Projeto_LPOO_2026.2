package view;

import java.awt.Color;

import java.awt.Font;

import javax.swing.JPanel;
import javax.swing.AbstractCellEditor;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableRowSorter;

import controller.ChaveController;
import controller.SolicitacaoChaveController;
import model.Chave;
import model.SolicitacaoChave;
import model.Usuario;
import relatorio.RelatorioChaves;

import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.SystemColor;


import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ActionEvent;

import java.awt.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Cursor;

public class MenuChavesPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTable table;
    private JTextField txtBuscar;
    private Usuario usuarioLogado;
    private SolicitacaoChaveController solicitacaoController;
    private ChaveController chaveController;
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> sorter;

    public MenuChavesPanel(Usuario usuarioLogado) {
    	
    	 this.usuarioLogado = usuarioLogado;
    	 this.solicitacaoController = new SolicitacaoChaveController();
    	 this.chaveController = new ChaveController();

        setBackground(new Color(227, 227, 227));
        

        JButton btnReportar = new JButton("Reportar Perda / Recuperar");
        btnReportar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnReportar.addActionListener(e -> reportarOuRecuperarChave());
        btnReportar.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnPDF = new JButton("Gerar PDF");
        btnPDF.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnPDF.setFont(new Font("Arial", Font.PLAIN, 14));
        btnPDF.addActionListener(e -> {
            JFileChooser seletor = new JFileChooser();
            seletor.setDialogTitle("Salvar relatório PDF");
            seletor.setSelectedFile(new java.io.File("Relatorio_Chaves.pdf"));

           int opcao = seletor.showSaveDialog(this);
            if (opcao == JFileChooser.APPROVE_OPTION) {
                String caminho = seletor.getSelectedFile().getAbsolutePath();
                if (!caminho.toLowerCase().endsWith(".pdf")) {
                    caminho += ".pdf";
                }
                try {
                    List<SolicitacaoChave> solicitacoes =solicitacaoController.listarEstadoChaves();
                    RelatorioChaves.gerarPDF(solicitacoes, caminho);
                    JOptionPane.showMessageDialog(this, "Relatório PDF gerado com sucesso!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,"Erro ao gerar relatório: " + ex.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        txtBuscar = new JTextField();
        txtBuscar.setForeground(new Color(128, 128, 128));
        txtBuscar.setText("Buscar sala...");
        txtBuscar.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (txtBuscar.getText().equals("Buscar sala...")) {
                    txtBuscar.setText("");
                    txtBuscar.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (txtBuscar.getText().trim().isEmpty()) {
                    txtBuscar.setText("Buscar sala...");
                    txtBuscar.setForeground(new Color(128, 128, 128));
                }
            }
        });
        txtBuscar.setBorder(new LineBorder(new Color(190, 185, 165)));
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTabela();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTabela();
            }
            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTabela();
            }
        });

        JScrollPane scrollPane = new JScrollPane();

        table = new JTable();
        table.setForeground(new Color(0, 0, 0));
        table.setBackground(SystemColor.control);

        modelo = new DefaultTableModel(
        	    null,
        	    new String[] {
        	        "ID Chave",
        	        "ID Solicitação",
        	        "Sala / Bloco",
        	        "Status",
        	        "Responsável Atual",
        	        "ID Responsável",
        	        "Hora Retirada",
        	        "Ação"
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
        	};
        	table.setModel(modelo);
        	ocultarColuna(0);
        	ocultarColuna(1);
        	ocultarColuna(5);
        	sorter = new TableRowSorter<>(modelo);
        	table.setRowSorter(sorter);
        	table.getColumnModel().getColumn(7)
            .setCellRenderer(new BotaoRenderer());
             table.getColumnModel().getColumn(7)
            .setCellEditor(new BotaoEditor());
            addComponentListener(new ComponentAdapter() {
     		    @Override
     		    public void componentShown(ComponentEvent e) {
     		        carregarChaves();
     		    }
     		});
        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setRowHeight(32);
        table.setGridColor(new Color(215, 215, 215));
        table.setSelectionBackground(new Color(15, 43, 105));
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 15));
        table.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 40));
        table.getTableHeader().setReorderingAllowed(false);

        table.getColumnModel().getColumn(2).setPreferredWidth(285);
       table.getColumnModel().getColumn(3).setPreferredWidth(175);
       table.getColumnModel().getColumn(4).setPreferredWidth(210);
       table.getColumnModel().getColumn(6).setPreferredWidth(160);
       table.getColumnModel().getColumn(7).setPreferredWidth(120);
        scrollPane.setViewportView(table);
        
        JLabel lblNewLabel = new JLabel("Controle de Chaves da SEPDEC");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        
        JLabel lblNewLabel_1 = new JLabel("Registre coleta e devolução das chaves no sistema!");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));

        GroupLayout gl_panel = new GroupLayout(this);
        gl_panel.setHorizontalGroup(
        	gl_panel.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_panel.createSequentialGroup()
        			.addGap(12)
        			.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
        				.addGroup(gl_panel.createSequentialGroup()
        					.addComponent(btnReportar, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
        					.addGap(8)
        					.addComponent(btnPDF, GroupLayout.PREFERRED_SIZE, 145, GroupLayout.PREFERRED_SIZE)
        					.addGap(8)
        					.addComponent(txtBuscar, GroupLayout.DEFAULT_SIZE, 616, Short.MAX_VALUE))
        				.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 1027, Short.MAX_VALUE))
        			.addGap(12))
        		.addGroup(gl_panel.createSequentialGroup()
        			.addContainerGap()
        			.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 306, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap(735, Short.MAX_VALUE))
        		.addGroup(gl_panel.createSequentialGroup()
        			.addContainerGap()
        			.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 184, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap(857, Short.MAX_VALUE))
        );
        gl_panel.setVerticalGroup(
        	gl_panel.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_panel.createSequentialGroup()
        			.addGap(6)
        			.addComponent(lblNewLabel)
        			.addPreferredGap(ComponentPlacement.UNRELATED)
        			.addComponent(lblNewLabel_1)
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
        				.addComponent(btnReportar, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
        				.addComponent(btnPDF, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
        				.addComponent(txtBuscar, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE))
        			.addGap(12)
        			.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE)
        			.addGap(12))
        );

        setLayout(gl_panel);
        
    }
	
    private void pegarChave(int idChave) {
        try {
            Chave chave = chaveController.buscarPorId(idChave);
            if (chave == null ||
                !chave.getStatus().equals("Disponivel")) {
                JOptionPane.showMessageDialog(this,"Esta chave não está mais disponível.");
                carregarChaves();
                return;
            }
            SolicitacaoChave solicitacao = new SolicitacaoChave( usuarioLogado,chave, LocalDateTime.now());
            solicitacaoController.cadastrarSolicitacao(solicitacao);
            JOptionPane.showMessageDialog(this,"Chave retirada com sucesso!");
            carregarChaves();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,e.getMessage(),"Erro ao retirar chave",JOptionPane.ERROR_MESSAGE);
            carregarChaves();
        }
    }	
    
    private void devolverChave(int idSolicitacao) {
        int opcao = JOptionPane.showConfirmDialog(this,"Deseja realmente devolver esta chave?","Confirmar Devolução",JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            try {
                solicitacaoController.finalizarSolicitacao(idSolicitacao, usuarioLogado.getIdUsuario());
                JOptionPane.showMessageDialog(this,"Chave devolvida com sucesso!");
                carregarChaves();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,"Erro ao devolver chave: " + e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void ocultarColuna(int indice) {
        TableColumn coluna = table.getColumnModel().getColumn(indice);
        coluna.setMinWidth(0);
        coluna.setMaxWidth(0);
        coluna.setPreferredWidth(0);
    }
    
    private void carregarChaves() {
        try {
            modelo.setRowCount(0);
            List<SolicitacaoChave> lista =solicitacaoController.listarEstadoChaves();
            DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
            for (SolicitacaoChave solicitacao : lista) {
                Chave chave = solicitacao.getChave();
                String status = chave.getStatus();
                String responsavel = "-";
                int idResponsavel = 0;
                String hora = "-";
                if ("Ocupada".equalsIgnoreCase(status)) {
                    if (solicitacao.getUsuario() != null) {
                        responsavel = solicitacao.getUsuario().getNome();
                        idResponsavel = solicitacao.getUsuario().getIdUsuario();
                    }
                    if (solicitacao.getHoraRetirada() != null) {
                        hora = solicitacao.getHoraRetirada().format(formatoHora);
                    }
                } else if ("Perdida".equalsIgnoreCase(status)) {
                    responsavel = "Extraviada";
                }
                modelo.addRow(new Object[] {
                    chave.getId(),
                    solicitacao.getId(),
                    chave.getSala(),
                    status,
                    responsavel,
                    idResponsavel,
                    hora,
                    ""
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar as chaves: " + e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);
        }
    }
   private JButton criarBotaoAcao(int linha) {
        int linhaModelo = table.convertRowIndexToModel(linha);
        String status = modelo.getValueAt(linhaModelo, 3).toString();
        JButton botao = new JButton();
        if ("Disponivel".equalsIgnoreCase(status)) {
            botao.setText("Pegar");
            botao.setEnabled(true);
        } else if ("Ocupada".equalsIgnoreCase(status)) {
            botao.setText("Devolver");
            int idResponsavel = (int) modelo.getValueAt(linhaModelo, 5);
            boolean podeDevolver =
                    idResponsavel == usuarioLogado.getIdUsuario();
            botao.setEnabled(podeDevolver);
        } else {
            botao.setText("Indisponível");
            botao.setEnabled(false);
        }
        return botao;
    }
  
  private class BotaoRenderer implements TableCellRenderer {
	    @Override
	    public Component getTableCellRendererComponent(
	            JTable tabela,
	            Object valor,
	            boolean selecionado,
	            boolean foco,
	            int linha,
	            int coluna) {
	        JButton botao = criarBotaoAcao(linha);
	        return botao;
	    }
	}
   
  private class BotaoEditor extends AbstractCellEditor implements TableCellEditor {
	    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		private JButton botao;
	    private int idChave;
	    private int idSolicitacao;
	    private String status;

  public BotaoEditor() {
   botao = new JButton();
   botao.addActionListener(e -> {
       fireEditingStopped();
       if ("Disponivel".equalsIgnoreCase(status)) {
          pegarChave(idChave);
       } else if ("Ocupada".equalsIgnoreCase(status)) {
           devolverChave(idSolicitacao);
       }
   });
}  
  public Component getTableCellEditorComponent(JTable tabela, Object valor,boolean selecionado,int linha,int coluna) {
      int linhaModelo = tabela.convertRowIndexToModel(linha);
      idChave = (int) modelo.getValueAt(linhaModelo, 0);
      idSolicitacao = (int) modelo.getValueAt(linhaModelo, 1);
      status = modelo.getValueAt(linhaModelo, 3).toString();
      JButton botaoConfigurado = criarBotaoAcao(linha);
      botao.setText(botaoConfigurado.getText());
      botao.setEnabled(botaoConfigurado.isEnabled());
      return botao;
  }
  public Object getCellEditorValue() {
      return botao.getText();
  }
  }
  
  private void reportarOuRecuperarChave() {

	    int linhaSelecionada = table.getSelectedRow();
	    if (linhaSelecionada == -1) {
	        JOptionPane.showMessageDialog(this,"Selecione uma chave na tabela.","Atenção",JOptionPane.WARNING_MESSAGE);
	        return;
	    }
	    int linhaModelo = table.convertRowIndexToModel(linhaSelecionada);
	    int idChave = Integer.parseInt(modelo.getValueAt(linhaModelo, 0).toString());

	    String nomeSala = modelo.getValueAt(linhaModelo, 2).toString();
	    String statusAtual = modelo.getValueAt(linhaModelo, 3).toString();
	    String novoStatus;
	    String mensagem;
	    String titulo;

	    if ("Perdida".equalsIgnoreCase(statusAtual)) {
	        novoStatus = "Disponivel";
	        titulo = "Recuperar Chave";
	        mensagem = "Deseja confirmar a recuperação da chave \"" 
	                   + nomeSala + "\"?";
	    } else {
	        novoStatus = "Perdida";
	        titulo = "Reportar Perda";
	        mensagem = "Deseja marcar a chave \"" 
	                   + nomeSala + "\" como perdida?";
	    }
	    int opcao = JOptionPane.showConfirmDialog(this,mensagem,titulo,JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	    if (opcao != JOptionPane.YES_OPTION) {
	        return;
	    }
	    try {
	        chaveController.atualizarStatus(idChave, novoStatus);
	     JOptionPane.showMessageDialog(this,novoStatus.equals("Perdida")? "Chave marcada como perdida!": "Chave recuperada com sucesso!","Sucesso", JOptionPane.INFORMATION_MESSAGE);
	        carregarChaves();
	    } catch (Exception e) {
	        JOptionPane.showMessageDialog( this,"Erro ao atualizar status da chave: " + e.getMessage(),"Erro", JOptionPane.ERROR_MESSAGE
	        );
	    }
	}
  private void filtrarTabela() {
	    String texto = txtBuscar.getText().trim();
	    if (texto.isEmpty() || texto.equals("Buscar sala...")) {
	        sorter.setRowFilter(null);
	    } else {
	        sorter.setRowFilter(
	            RowFilter.regexFilter(
	                "(?i)" + Pattern.quote(texto),
	                2
	            )
	        );
	    }
	}
}




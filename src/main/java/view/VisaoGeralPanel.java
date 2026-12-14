package view;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import controller.VisaoGeralController;
import exception.VisaoGeralException;
import model.AtividadeRecente;
import model.ResumoVisaoGeral;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;

public class VisaoGeralPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable tableVisaoGeral;
	private VisaoGeralController visaoGeralController = new VisaoGeralController();
	private JLabel lblSalasOcupadas;
	private JLabel lblViaturasEmRota;
	private JLabel lblPessoasNoPredio;

	/**
	 * Create the panel.
	 */
	public VisaoGeralPanel() {
		setBackground(new Color(255, 255, 255));
		setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 159, 1260, 410);
		add(scrollPane);
		
		tableVisaoGeral = new JTable();
		tableVisaoGeral.setFont(new Font("Tahoma", Font.PLAIN, 14));
		tableVisaoGeral.setBackground(SystemColor.control);
		tableVisaoGeral.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Data Hora", "Registros Do Sistema"
			})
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
		
		tableVisaoGeral.getColumnModel().getColumn(0).setPreferredWidth(115);
		tableVisaoGeral.getColumnModel().getColumn(1).setPreferredWidth(209);
		scrollPane.setViewportView(tableVisaoGeral);
		
		JPanel panel = new JPanel();
		panel.setBounds(112, 11, 317, 83);
		add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Quantidade De Chaves/Salas Ocupadas");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(10, 11, 297, 21);
		panel.add(lblNewLabel);
		
		lblSalasOcupadas = new JLabel("0 / 0");
		lblSalasOcupadas.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblSalasOcupadas.setHorizontalAlignment(SwingConstants.CENTER);
		lblSalasOcupadas.setBounds(10, 32, 297, 40);
		panel.add(lblSalasOcupadas);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(439, 11, 359, 83);
		add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabelStatusViaturas = new JLabel("Quantidade De Viaturas Em Missão");
		lblNewLabelStatusViaturas.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabelStatusViaturas.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabelStatusViaturas.setBounds(10, 11, 339, 21);
		panel_1.add(lblNewLabelStatusViaturas);
		
		lblViaturasEmRota = new JLabel("0 / 0");
		lblViaturasEmRota.setHorizontalAlignment(SwingConstants.CENTER);
		lblViaturasEmRota.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblViaturasEmRota.setBounds(10, 32, 339, 40);
		panel_1.add(lblViaturasEmRota);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBounds(808, 11, 326, 83);
		add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblNewLabelStatusVisitantes = new JLabel("Quantidade Visitantes No Prédio");
		lblNewLabelStatusVisitantes.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabelStatusVisitantes.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabelStatusVisitantes.setBounds(10, 11, 306, 21);
		panel_2.add(lblNewLabelStatusVisitantes);
		
		lblPessoasNoPredio = new JLabel("0");
		lblPessoasNoPredio.setHorizontalAlignment(SwingConstants.CENTER);
		lblPessoasNoPredio.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblPessoasNoPredio.setBounds(10, 32, 306, 40);
		panel_2.add(lblPessoasNoPredio);
		
		JLabel lblNewLabelTitulo = new JLabel("Atividade Recente Na SEPDEC ");
		lblNewLabelTitulo.setForeground(new Color(0, 128, 192));
		lblNewLabelTitulo.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
		lblNewLabelTitulo.setBounds(10, 136, 285, 23);
		add(lblNewLabelTitulo);
		
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				atualizarCards();
				carregarTabela();
			}
		});

		atualizarCards();
		carregarTabela();
	}
	
	public void atualizarCards() {
		try {
			ResumoVisaoGeral resumo = visaoGeralController.buscarResumo();
			lblSalasOcupadas.setText(resumo.getSalasOcupadas() + " / " + resumo.getTotalSalas());
			lblViaturasEmRota.setText(resumo.getViaturasEmRota() + " / " + resumo.getTotalViaturas());
			lblPessoasNoPredio.setText(String.valueOf(resumo.getPessoasNoPredio()));
		} catch (VisaoGeralException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public void carregarTabela() {
		try {
			DefaultTableModel modelo = (DefaultTableModel) tableVisaoGeral.getModel();
			modelo.setRowCount(0);
			
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			List<AtividadeRecente> atividades = visaoGeralController.listarAtividadesRecentes();
			
			for (AtividadeRecente atividade : atividades) {
				String dataFormatada = (atividade.getDataHora() != null) ? atividade.getDataHora().format(formato) : "-";
				modelo.addRow(new Object[] { dataFormatada, atividade.getDescricao() });
			}
		} catch (VisaoGeralException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
}

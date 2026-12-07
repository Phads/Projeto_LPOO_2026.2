package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;

public class ManutencaoViaturasPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTable table;

	/**
	 * Create the panel.
	 */
	public ManutencaoViaturasPanel() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Registrar Viatura em Manutenção");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel.setBounds(10, 11, 217, 21);
		add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Viatuaras:");
		lblNewLabel_1.setBounds(10, 46, 67, 12);
		add(lblNewLabel_1);
		
		JComboBox<String> comboBox = new JComboBox<>();
		comboBox.setModel(new DefaultComboBoxModel<>(new String[] {"Viaturas cadastradas"}));
		comboBox.setBounds(76, 43, 161, 20);
		add(comboBox);
		
		JComboBox<String> comboBox_2 = new JComboBox<>();
		comboBox_2.setModel(new DefaultComboBoxModel<>(new String[] {"Preventiva", "Corretiva", "Sinistro", "Reparo"}));
		comboBox_2.setBounds(303, 42, 119, 20);
		add(comboBox_2);
		
		JLabel lblNewLabel_1_1 = new JLabel("Tipo:");	
		lblNewLabel_1_1.setBounds(272, 46, 46, 12);
		add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_2 = new JLabel("Oficinal / Locadora:");
		lblNewLabel_2.setBounds(443, 46, 119, 12);
		add(lblNewLabel_2);
		
		textField = new JTextField();
		textField.setBounds(562, 43, 145, 19);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(836, 43, 243, 19);
		add(textField_1);
		textField_1.setColumns(10);
		
		JButton btnNewButton = new JButton("Enviar p/ Manutenção");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(1110, 42, 160, 20);
		add(btnNewButton);
		
		JLabel lblNewLabel_3 = new JLabel("Motivo / Serviço:");
		lblNewLabel_3.setBounds(731, 46, 105, 12);
		add(lblNewLabel_3);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 119, 1260, 460);
		add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Viatura / Placa", "Tipo", "Oficina", "Descri\u00E7\u00E3o do Servi\u00E7o", "Data Entrada", "Data Conclus\u00E3o", "Status"
			}
		));
		scrollPane.setViewportView(table);
		
		JButton btnNewButton_2 = new JButton("Concluir Manutenção");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2.setBounds(10, 78, 160, 20);
		add(btnNewButton_2);
		
		JButton btnNewButton_2_1 = new JButton("Gerar Relatório");
		btnNewButton_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2_1.setBounds(187, 78, 128, 20);
		add(btnNewButton_2_1);
		
		
	}
}

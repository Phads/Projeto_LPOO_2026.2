package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import controller.ViaturaController;
import exception.ViaturaException;
import model.Viatura;

public class FormEditarViaturaDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtNome;
	private JTextField txtPlaca;
	private JComboBox<String> comboBox;
	private ViaturaController controller = new ViaturaController();
	private Viatura viatura;

	public FormEditarViaturaDialog(Viatura viatura) {
		this.viatura = viatura;
		setModal(true);
		setTitle("Edição do Cadastro da Viatura");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblNome = new JLabel("Nome:");
		lblNome.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNome.setBounds(10, 21, 81, 14);
		contentPanel.add(lblNome);

		txtNome = new JTextField();
		txtNome.setBounds(101, 10, 323, 36);
		contentPanel.add(txtNome);
		txtNome.setColumns(10);
		txtNome.setText(viatura.getVeiculo());

		JLabel lblPlaca = new JLabel("Placa:");
		lblPlaca.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblPlaca.setBounds(10, 73, 81, 14);
		contentPanel.add(lblPlaca);

		txtPlaca = new JTextField();
		txtPlaca.setBounds(101, 62, 323, 36);
		contentPanel.add(txtPlaca);
		txtPlaca.setColumns(10);
		txtPlaca.setText(viatura.getPlaca());

		JLabel lblStatus = new JLabel("Status:");
		lblStatus.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblStatus.setBounds(10, 143, 81, 14);
		contentPanel.add(lblStatus);

		comboBox = new JComboBox<String>();
		comboBox.setModel(new DefaultComboBoxModel<String>(new String[] { "Na Base", "Em Rota", "Manutenção" }));
		comboBox.setBounds(101, 132, 323, 36);
		contentPanel.add(comboBox);

		if (viatura.getStatus() != null) {
			for (int i = 0; i < comboBox.getItemCount(); i++) {
				if (comboBox.getItemAt(i).equalsIgnoreCase(viatura.getStatus())) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}

		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton salvarButton = new JButton("Salvar");
		salvarButton.setActionCommand("OK");
		salvarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String placa = txtPlaca.getText().trim().toUpperCase();
		    	
		    	if (!placaValida(placa)) {
		    		JOptionPane.showMessageDialog(
		    				FormEditarViaturaDialog.this,
		    				"Placa inválida use o padrão antigo (ABC-1234) ou Mercosul (ABC1D23).",
		    				"Placa inválida ",
		    				JOptionPane.WARNING_MESSAGE
		    		);
		    		txtPlaca.requestFocus();
		    		return;
		    	}
				
				try {
					FormEditarViaturaDialog.this.viatura.setVeiculo(txtNome.getText().trim());
					FormEditarViaturaDialog.this.viatura.setPlaca(placa.replace("-", ""));
					FormEditarViaturaDialog.this.viatura.setStatus(comboBox.getSelectedItem().toString());

					controller.atualizarViatura(FormEditarViaturaDialog.this.viatura);
					JOptionPane.showMessageDialog(FormEditarViaturaDialog.this, "Viatura atualizada com sucesso!");
					dispose();
				} catch (ViaturaException ex) {
					JOptionPane.showMessageDialog(FormEditarViaturaDialog.this, ex.getMessage(), "Erro",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPane.add(salvarButton);
		getRootPane().setDefaultButton(salvarButton);

		JButton cancelButton = new JButton("Cancelar");
		cancelButton.setActionCommand("Cancel");
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		buttonPane.add(cancelButton);
	}
	
	private boolean placaValida (String placa) {
    	if (placa == null) {
    		return false;
    	}
    	String placaLimpa = placa.trim().toUpperCase();
    	return placaLimpa.matches("^([A-Z]{3}-?[0-9]{4}|[A-Z]{3}[0-9][A-Z][0-9]{2})$");
    }
}
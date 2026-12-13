package view;

import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.ChaveController;
import model.Chave;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FormEditarInfoChavesDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textField_3;
	private JComboBox<String> comboBoxStatusDialog;
	private JComboBox<String> comboBoxSetorDialog;
	private ChaveController controller;
    private Chave chave;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
	}

	/**
	 * Create the dialog.
	 */
	public FormEditarInfoChavesDialog(Chave chave, ChaveController controller) {
		 this.chave = chave;
	      this.controller = controller;
		setTitle("Edição de Registro de Chaves");
		setBounds(100, 100, 450, 300);
		 setModal(true); 
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel_1 = new JLabel("Nome Chave");
			lblNewLabel_1.setBounds(10, 10, 80, 14);
			contentPanel.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_2 = new JLabel("Setor");
			lblNewLabel_2.setBounds(10, 85, 46, 14);
			contentPanel.add(lblNewLabel_2);
		}
		{
			JLabel lblNewLabel_3 = new JLabel("Status do Sistema");
			lblNewLabel_3.setBounds(253, 85, 111, 14);
			contentPanel.add(lblNewLabel_3);
		}
		{
			textField_3 = new JTextField();
			textField_3.setColumns(10);
			textField_3.setBounds(10, 32, 171, 20);
			contentPanel.add(textField_3);
		}
		{
			comboBoxStatusDialog = new JComboBox<>();
			comboBoxStatusDialog.addItem("Disponivel");
	        comboBoxStatusDialog.addItem("Ocupada");
	        comboBoxStatusDialog.addItem("Perdida");
			comboBoxStatusDialog.setBounds(253, 110, 171, 22);
			contentPanel.add(comboBoxStatusDialog);
		}
		{
			comboBoxSetorDialog = new JComboBox<>();
			comboBoxSetorDialog.addItem("Engenharia");
	        comboBoxSetorDialog.addItem("Tecnologia");
	        comboBoxSetorDialog.addItem("Monitoramento");
	        comboBoxSetorDialog.addItem("Estoque");
	        comboBoxSetorDialog.addItem("Sala de Reuniões");
	        comboBoxSetorDialog.addItem("Auditorio");
	        comboBoxSetorDialog.addItem("Gabinete");
			comboBoxSetorDialog.setBounds(10, 110, 171, 22);
			contentPanel.add(comboBoxSetorDialog);
		}
		{
		    preencherCampos();
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				 okButton.addActionListener(new ActionListener() {
			            public void actionPerformed(ActionEvent e) {
			                atualizarChave();
			            }
			        });
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cancel");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	private void preencherCampos() {
        textField_3.setText(chave.getSala());
        comboBoxSetorDialog.setSelectedItem(chave.getSetor());
        comboBoxStatusDialog.setSelectedItem(chave.getStatus());
    }
	private void atualizarChave() {
        try {
            chave.setSala(textField_3.getText().trim());
            chave.setSetor(comboBoxSetorDialog.getSelectedItem().toString());
            chave.setStatus(comboBoxStatusDialog.getSelectedItem().toString());
            controller.atualizarChave(chave);
            dispose();
        } catch (Exception e) {
        	 JOptionPane.showMessageDialog(this,e.getMessage(),"Erro ao atualizar chave",JOptionPane.ERROR_MESSAGE );
        }
    }


}

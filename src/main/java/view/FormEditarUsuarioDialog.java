package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.UsuarioController;
import exception.UsuarioException;
import model.Usuario;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class FormEditarUsuarioDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JPasswordField passwordField;
	private UsuarioController usuarioController = new UsuarioController();
	private Usuario usuario;
	private JComboBox<String> comboBoxPerfil;
	private JComboBox<String> comboBoxStatus;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
	
	}
	
	/**
	 * Create the dialog.
	 */
	public FormEditarUsuarioDialog(Usuario usuario) {
		 this.usuario = usuario;
		setTitle("Editar usuário");
		setBounds(100, 100, 450, 372);
		 setModal(true); 
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabelNomeCompleto = new JLabel("Nome completo:");
			lblNewLabelNomeCompleto.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabelNomeCompleto.setBounds(10, 15, 105, 12);
			contentPanel.add(lblNewLabelNomeCompleto);
		}
		{
			textField = new JTextField();
			textField.setColumns(10);
			textField.setBounds(105, 66, 255, 25);
			contentPanel.add(textField);
		}
		{
			JLabel lblNewLabelLogin = new JLabel("Login:");
			lblNewLabelLogin.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabelLogin.setBounds(10, 71, 44, 12);
			contentPanel.add(lblNewLabelLogin);
		}
		{
			JLabel lblNewLabelSenha = new JLabel("Senha:");
			lblNewLabelSenha.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabelSenha.setBounds(10, 122, 44, 12);
			contentPanel.add(lblNewLabelSenha);
		}
		{
			JLabel lblNewLabelPerfil = new JLabel("Perfil:");
			lblNewLabelPerfil.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabelPerfil.setBounds(10, 177, 44, 12);
			contentPanel.add(lblNewLabelPerfil);
		}
		{
			JLabel lblNewLabelStatus = new JLabel("Status:");
			lblNewLabelStatus.setFont(new Font("Tahoma", Font.PLAIN, 12));
			lblNewLabelStatus.setBounds(10, 235, 44, 12);
			contentPanel.add(lblNewLabelStatus);
		}
		{
			textField_1 = new JTextField();
			textField_1.setColumns(10);
			textField_1.setBounds(105, 10, 255, 25);
			contentPanel.add(textField_1);
		}
		{
			passwordField = new JPasswordField();
			passwordField.setBounds(105, 117, 255, 25);
			contentPanel.add(passwordField);
		}
		{

		    comboBoxPerfil = new JComboBox<String>();
		    comboBoxPerfil.setModel(new DefaultComboBoxModel<String>(new String[] {"admin", "servidor geral", "motorista", "recepcionista"}));
			comboBoxPerfil.setBounds(105, 172, 255, 25);
			contentPanel.add(comboBoxPerfil);
		}
		{
			comboBoxStatus = new JComboBox<String>();
			comboBoxStatus.setModel(new DefaultComboBoxModel<String>(new String[] {"Ativo", "Inativo"} ));
			comboBoxStatus.setBounds(105, 230, 255, 25);
			contentPanel.add(comboBoxStatus);
			 preencherCampos();
		}
		{
			 JPanel buttonPane = new JPanel();
			    buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			    getContentPane().add(buttonPane, BorderLayout.SOUTH);

			    JButton okButton = new JButton("Salvar");
			    okButton.addActionListener(new ActionListener() {
			        public void actionPerformed(ActionEvent e) {
			            atualizarUsuario();
			        }
			    });

			    buttonPane.add(okButton);
			    getRootPane().setDefaultButton(okButton);

			    JButton cancelButton = new JButton("Cancelar");
			    cancelButton.addActionListener(new ActionListener() {
			        public void actionPerformed(ActionEvent e) {
			            dispose();
			        }
			    });

			    buttonPane.add(cancelButton);
			}
		}
	
	private void preencherCampos() {

	    textField_1.setText(usuario.getNome());
	    textField.setText(usuario.getLogin());
	    passwordField.setText("");

	    comboBoxPerfil.setSelectedItem(usuario.getRole());
	    comboBoxStatus.setSelectedItem(usuario.getStatus());
	}
	private void atualizarUsuario() {

	    try {
	        String nome = textField_1.getText();
	        String login = textField.getText();
	        String senhaDigitada = new String(passwordField.getPassword()).trim();
	        String senhaFinal = senhaDigitada.isEmpty() ? usuario.getSenha() : senhaDigitada;
	        String perfil = comboBoxPerfil.getSelectedItem().toString();
	        String status = comboBoxStatus.getSelectedItem().toString();
	        Usuario usuarioAtualizado = new Usuario(
	            nome,
	            login,
	            senhaFinal,
	            perfil,
	            status
	        );
	        usuarioAtualizado.setIdUsuario(usuario.getIdUsuario());
	        usuarioController.atualizarUsuario(usuarioAtualizado);
	        JOptionPane.showMessageDialog(this,"Usuário atualizado com sucesso!");
	        dispose();
	    } catch (UsuarioException e) {
	        JOptionPane.showMessageDialog(this,e.getMessage(),"Erro ao atualizar usuário",JOptionPane.ERROR_MESSAGE );
	    }
	}

}

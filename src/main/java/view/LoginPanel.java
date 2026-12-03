package view;

import javax.swing.JPanel;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import controller.UsuarioController;
import model.Usuario;
import exception.UsuarioException;

import java.awt.Font;

public class LoginPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField txtOpa;
	private UsuarioController usuarioController = new UsuarioController();

	/**
	 * Create the panel.
	 */
	public LoginPanel() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Usuário");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel.setBounds(502, 214, 46, 14);
		add(lblNewLabel);
		
		txtOpa = new JTextField();
		txtOpa.setBounds(502, 232, 265, 29);
		add(txtOpa);
		txtOpa.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Senha");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(502, 269, 46, 14);
		add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(502, 284, 265, 29);
		add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Entrar");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String login = txtOpa.getText();
                    String senha = textField.getText();
                    Usuario usuario = usuarioController.login(login, senha);
                    JOptionPane.showMessageDialog(null,"Bem-vindo(a), " + usuario.getNome() + "!");
                    java.awt.Container painelPrincipal = getParent();
                    CardLayout proximaTela = (CardLayout) painelPrincipal.getLayout();
   proximaTela.show(painelPrincipal,"telaAdminRegistrarChaves");
                } catch (UsuarioException exception) {
                    JOptionPane.showMessageDialog(null,exception.getMessage(),"Erro no login",JOptionPane.ERROR_MESSAGE);
                }
            }		
		});
		
		btnNewButton.setBounds(581, 352, 111, 29);
		add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("SEPDEC Gestão Logistica");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setBounds(502, 133, 271, 20);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Login");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setBounds(502, 164, 266, 20);
		add(lblNewLabel_3);

	}
}

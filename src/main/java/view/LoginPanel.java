package view;

import javax.swing.JPanel;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import controller.UsuarioController;
import model.Usuario;
import exception.UsuarioException;


import java.awt.Font;
import javax.swing.JPasswordField;
import java.awt.Cursor;

public class LoginPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtOpa;
	private UsuarioController usuarioController = new UsuarioController();
	private AppFrame appFrame;
	private JPasswordField passwordField;
	/**
	 * Create the panel.
	 */
	
	public LoginPanel(AppFrame appFrame) {
		this.appFrame = appFrame;
		setLayout(null);
		JLabel lblNewLabel = new JLabel("Usuário");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel.setBounds(502, 214, 46, 14);
		add(lblNewLabel);
		
		txtOpa = new JTextField();
		txtOpa.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtOpa.setBounds(502, 232, 265, 29);
		add(txtOpa);
		txtOpa.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Senha");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(502, 269, 46, 14);
		add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("Entrar");
		btnNewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String login = txtOpa.getText();
                    String senha = new String(passwordField.getPassword());
                    Usuario usuario = usuarioController.login(login, senha);
                    JOptionPane.showMessageDialog(null,"Bem-vindo(a), " + usuario.getNome() + "!");
                    appFrame.setUsuarioLogado(usuario);
                    appFrame.navWindow("name_visaoGeralPanel");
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
		
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Tahoma", Font.PLAIN, 13));
		passwordField.setBounds(502, 294, 265, 31);
		add(passwordField);

	}
	
	public void limparCredenciais() {
		txtOpa.setText("");
		passwordField.setText("");
		txtOpa.requestFocusInWindow();
	}
}

package view;

import java.awt.EventQueue;
import java.awt.CardLayout;

import javax.swing.JButton; 
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import model.Usuario;

import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.Cursor;


public class AppFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Usuario usuarioLogado;
	private MenuChavesPanel menuChavesPanel;
	private LoginPanel loginPanel;
	private JanelaPortariaPanel janelaPortariaPanel;
	private JButton botaoLogout; 
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppFrame frame = new AppFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AppFrame() {
		setTitle("Sistema de Logística e Controle da Defesa Civil");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				if (janelaPortariaPanel != null) {
					janelaPortariaPanel.encerrarRecursos();
				}
				dispose();
			}
		});
		setBounds(100, 100, 1300, 600);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		botaoLogout = new JButton("Sair");
		botaoLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		botaoLogout.setVisible(false); 
		botaoLogout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int confirmar = JOptionPane.showConfirmDialog(
						AppFrame.this,
						"Deseja sair do sistema?",
						"Confirmar fazer logout",
						JOptionPane.YES_NO_OPTION,
						JOptionPane.QUESTION_MESSAGE
				);
				
				if (confirmar == JOptionPane.YES_OPTION) {
					setUsuarioLogado(null);
					if (loginPanel != null) {
						loginPanel.limparCredenciais(); 
					}
					navWindow("name_loginPanel");
				}
				
			}
		});
		menuBar.add(botaoLogout);
		
		JMenuItem mntmNewMenuItem_5 = new JMenuItem("Visão Geral");
		mntmNewMenuItem_5.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				navWindow("name_visaoGeralPanel");
			}
		});
		mntmNewMenuItem_5.setSelected(true);
		menuBar.add(mntmNewMenuItem_5);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Portaria/Acesso");
		mntmNewMenuItem_2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				navWindow("name_JanelaPortariaPanel");
			}
		});
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Chaves de Salas");
		mntmNewMenuItem_4.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			 public void actionPerformed(ActionEvent e) {
			        navWindow("name_menuChavesPanel");
			    }
		});
		menuBar.add(mntmNewMenuItem_4);
		menuBar.add(mntmNewMenuItem_2);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Viaturas");
		mntmNewMenuItem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				navWindow("name_menuVitaturasPanel");
			}
		});
		menuBar.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Manutenção de Frotas");
		mntmNewMenuItem_1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				navWindow("name_ManutençãoFrotaPanel");
			}
		});
		menuBar.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Administração");
		mntmNewMenuItem_3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				navWindow("telaAdminUsuarios");
			}
		});
		menuBar.add(mntmNewMenuItem_3);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		
		loginPanel = new LoginPanel(this); 
		contentPane.add(loginPanel, "name_loginPanel");
		loginPanel.setLayout(null);
		
		AdminRegistrarChavesPanel adminRegistrarChavesPanel = new AdminRegistrarChavesPanel();
		contentPane.add(adminRegistrarChavesPanel, "name_adminRegistrarChaves");
		
		MenuViaturasPanel menuViaturasPanel = new MenuViaturasPanel();
		contentPane.add(menuViaturasPanel, "name_menuVitaturasPanel");
		
		AdminUsuariosPermi adminUsuariosPermi = new AdminUsuariosPermi();
		contentPane.add(adminUsuariosPermi, "telaAdminUsuarios");
		CadastroViaturaPanel cadastroViaturaPanel = new CadastroViaturaPanel();
		contentPane.add(cadastroViaturaPanel, "name_cadastroViaturaPanel");

		VisaoGeralPanel visaoGeralPanel = new VisaoGeralPanel();
		contentPane.add(visaoGeralPanel, "name_visaoGeralPanel");

		janelaPortariaPanel = new JanelaPortariaPanel();
		contentPane.add(janelaPortariaPanel, "name_JanelaPortariaPanel");
		
		ManutencaoViaturasPanel manutencaoViaturasPanel = new ManutencaoViaturasPanel();
		contentPane.add(manutencaoViaturasPanel, "name_ManutençãoFrotaPanel");
	}
	
	public void navWindow(String viewName) {
	    if (viewName.equals("name_loginPanel")) {
	        CardLayout nav = (CardLayout) contentPane.getLayout();
	        nav.show(contentPane, viewName);
	        return;
	    }
	    if (usuarioLogado == null) {
	       JOptionPane.showMessageDialog(this,"Faça login para acessar o sistema.","Acesso não autorizado",JOptionPane.WARNING_MESSAGE);
	        CardLayout nav = (CardLayout) contentPane.getLayout();
	        nav.show(contentPane, "name_loginPanel");
	        return;
	    }
	    if (!podeAcessar(viewName)) {
	   JOptionPane.showMessageDialog(this,"Você não possui permissão para acessar esta tela.","Acesso negado",JOptionPane.WARNING_MESSAGE);
	        return;
	    }
	    CardLayout nav = (CardLayout) contentPane.getLayout();
	    nav.show(contentPane, viewName);
	}
	
	public void setUsuarioLogado(Usuario usuario) {
	    this.usuarioLogado = usuario;
	    
	    if (botaoLogout != null) {
	    	botaoLogout.setVisible(usuario != null);
	    }
	    
	    if (menuChavesPanel != null) {
	        contentPane.remove(menuChavesPanel);
	        menuChavesPanel = null;
	    }
	    
	    if (usuario != null) { 
	    menuChavesPanel = new MenuChavesPanel(usuario);
	    contentPane.add(menuChavesPanel, "name_menuChavesPanel");
	    }
	    contentPane.revalidate();
	    contentPane.repaint();
	}
	
	private boolean podeAcessar(String viewName) {
	    String role = usuarioLogado.getRole();
	    if (role.equalsIgnoreCase("Admin")) {
	        return true;
	    }
	    switch (role.toLowerCase()) {
	        case "servidor geral":
	            return viewName.equals("name_menuChavesPanel")
	            		||viewName.equals("name_visaoGeralPanel");
	        case "motorista":
	            return viewName.equals("name_menuChavesPanel")
	                    || viewName.equals("name_menuVitaturasPanel")
	                    || viewName.equals("name_ManutençãoFrotaPanel")
	                    ||viewName.equals("name_visaoGeralPanel");
	        case "recepcionista":
	            return viewName.equals("name_JanelaPortariaPanel")
	            		||viewName.equals("name_visaoGeralPanel");
	        default:
	            return false;
	    }
	}
	
	
	}



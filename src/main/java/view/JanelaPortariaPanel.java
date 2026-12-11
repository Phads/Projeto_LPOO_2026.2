package view;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import controller.LeitorOcrPlacaController;
import com.github.sarxos.webcam.Webcam;

public class JanelaPortariaPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel Panel;
	private TabelaPortaria TabelaPortaria;
	private JTextField RegistrarNomeText;
	private JTextField RegistrarPlacaText;
	private JTextField RegistrarDocumentoText;
	private JComboBox<String> TiposComboBox;
	private JTextField RegistrarVeiculoText;
	private JTextField RegistrarDestinoText;
	
	private Webcam webcam;
	private LeitorOcrPlacaController leitorOcr;

	/**
	 * Create the panel.
	 */
	public JanelaPortariaPanel() {

		setLayout(null);
		setForeground(new Color(255, 241, 230));
		setBackground(new Color(255, 255, 255));
		setBounds(100, 100, 1280, 580);
		Panel = new JPanel();
		Panel.setBackground(new Color(255, 255, 255));
		Panel.setBounds(0, 0, 1270, 569);
		Panel.setBorder(new EmptyBorder(5, 5, 5, 5));
		Panel.setLayout(null);

		JPanel CameraPanel = new JPanel();
		CameraPanel.setBackground(new Color(0, 0, 0));
		CameraPanel.setBounds(10, 10, 1250, 160);
		Panel.add(CameraPanel);
		CameraPanel.setLayout(new java.awt.BorderLayout());

		JPanel BarraSuperiorCam = new JPanel(new java.awt.BorderLayout());
		BarraSuperiorCam.setBackground(new Color(20, 20, 20));

		JLabel CameraAtualLabel = new JLabel("Câmera 01 - Entrada principal");
		CameraAtualLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
		CameraAtualLabel.setForeground(new Color(220, 220, 220));
		CameraPanel.add(CameraAtualLabel, java.awt.BorderLayout.WEST);

		JButton CapturarFotoButton = new JButton("Capturar Foto / Placa");
		CapturarFotoButton.setFont(new Font("Arial", Font.BOLD, 11));
		CapturarFotoButton.setBackground(new Color(220, 220, 220));
		BarraSuperiorCam.add(CapturarFotoButton, java.awt.BorderLayout.EAST);

		CameraPanel.add(BarraSuperiorCam, java.awt.BorderLayout.NORTH);
		
		webcam = Webcam.getDefault();
		
		if (webcam != null) {
			webcam.setViewSize(com.github.sarxos.webcam.WebcamResolution.VGA.getSize());
			com.github.sarxos.webcam.WebcamPanel painelVideo = new com.github.sarxos.webcam.WebcamPanel(webcam);
			painelVideo.setMirrored(true);
			CameraPanel.add(painelVideo, java.awt.BorderLayout.CENTER);
			
			leitorOcr = new LeitorOcrPlacaController(webcam, placaDetectada -> {
				SwingUtilities.invokeLater(() -> RegistrarPlacaText.setText(placaDetectada));
			
			});
			leitorOcr.iniciarLeitura();
		} else {
			JLabel SemCamLabel = new JLabel("[ ÁREA PLACA - Nenhuma webcam detectada ]",
					javax.swing.SwingConstants.CENTER);
			SemCamLabel.setFont(new Font("Monospaced", Font.BOLD, 12));
			SemCamLabel.setForeground(new Color(0, 200, 0));
			CameraPanel.add(SemCamLabel, java.awt.BorderLayout.CENTER);
		}

		CapturarFotoButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (webcam != null && webcam.isOpen()) {
					try {
						java.awt.image.BufferedImage foto = webcam.getImage();
						String nomeArquivo = "placa_" + System.currentTimeMillis() + ".png";
						javax.imageio.ImageIO.write(foto, "PNG", new java.io.File(nomeArquivo));
						
						String placaLida = (leitorOcr != null) ? leitorOcr.lerPlacaDeImagem(foto) : "";
						if (!placaLida.isEmpty()) {
							RegistrarPlacaText.setText(placaLida);

						
							JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
								"Foto capturada e salva como: " + nomeArquivo + "\nPlaca detectada: " + placaLida);
					    } else {
					    		JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
										"Foto capturada e salva como: " + nomeArquivo
										+ "\nNão foi possível identificar uma placa válida.");
					    }		
					
					} catch (Exception ex) {
						JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "Erro ao salvar imagem: " + ex.getMessage());
					}
				} else {
					RegistrarPlacaText.setText("XYZ-9876");
					JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
							"Modo Simulação: Captura realizada!\nPlaca preenchida automaticamente.");
				}
			}
		});

		TabelaPortaria = new TabelaPortaria();
		Panel.add(TabelaPortaria.getTabelaPortariaScrollPane());

		JPanel RegistroEntradaSaidaPanel = new JPanel();
		RegistroEntradaSaidaPanel.setBackground(new Color(255, 241, 230));
		RegistroEntradaSaidaPanel.setBounds(10, 179, 1250, 81);
		Panel.add(RegistroEntradaSaidaPanel);
		RegistroEntradaSaidaPanel.setLayout(null);

		JLabel RegistrarEntradaLabel = new JLabel("Novo registro de entrada");
		RegistrarEntradaLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		RegistrarEntradaLabel.setBounds(0, 0, 188, 18);
		RegistroEntradaSaidaPanel.add(RegistrarEntradaLabel);

		JLabel NomeEntradaLabel = new JLabel("Nome:");
		NomeEntradaLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		NomeEntradaLabel.setBounds(0, 33, 54, 12);
		RegistroEntradaSaidaPanel.add(NomeEntradaLabel);

		RegistrarNomeText = new JTextField();
		RegistrarNomeText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarNomeText.setBounds(54, 30, 134, 18);
		RegistroEntradaSaidaPanel.add(RegistrarNomeText);
		RegistrarNomeText.setColumns(10);

		JLabel RegistroPlacaLabel = new JLabel("Placa:");
		RegistroPlacaLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistroPlacaLabel.setBounds(0, 59, 44, 12);
		RegistroEntradaSaidaPanel.add(RegistroPlacaLabel);

		RegistrarPlacaText = new JTextField();
		RegistrarPlacaText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarPlacaText.setColumns(10);
		RegistrarPlacaText.setBounds(54, 56, 134, 18);
		RegistroEntradaSaidaPanel.add(RegistrarPlacaText);

		JLabel VeiculosLabel = new JLabel("Veículo:");
		VeiculosLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		VeiculosLabel.setBounds(311, 30, 44, 12);
		RegistroEntradaSaidaPanel.add(VeiculosLabel);

		RegistrarVeiculoText = new JTextField();
		RegistrarVeiculoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarVeiculoText.setColumns(10);
		RegistrarVeiculoText.setBounds(393, 27, 162, 18);
		RegistroEntradaSaidaPanel.add(RegistrarVeiculoText);

		JLabel RegistroDocumentoLabel = new JLabel("Documento:");
		RegistroDocumentoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistroDocumentoLabel.setBounds(311, 59, 79, 12);
		RegistroEntradaSaidaPanel.add(RegistroDocumentoLabel);

		RegistrarDocumentoText = new JTextField();
		RegistrarDocumentoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarDocumentoText.setColumns(10);
		RegistrarDocumentoText.setBounds(393, 56, 162, 18);
		RegistroEntradaSaidaPanel.add(RegistrarDocumentoText);

		RegistrarDestinoText = new JTextField();
		RegistrarDestinoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarDestinoText.setColumns(10);
		RegistrarDestinoText.setBounds(667, 30, 162, 18);
		RegistroEntradaSaidaPanel.add(RegistrarDestinoText);

		JLabel RegistroDestinoLabel = new JLabel("Destino:");
		RegistroDestinoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistroDestinoLabel.setBounds(613, 33, 44, 12);
		RegistroEntradaSaidaPanel.add(RegistroDestinoLabel);
		add(Panel);

		JLabel RegistroTipoLabel = new JLabel("Tipo:");
		RegistroTipoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistroTipoLabel.setBounds(626, 59, 31, 12);
		RegistroEntradaSaidaPanel.add(RegistroTipoLabel);

		TiposComboBox = new JComboBox<>();
		TiposComboBox
				.setModel(new DefaultComboBoxModel<>(new String[] { "Visitantes", "Entregador", "Veículo Terceiro" }));
		TiposComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
		TiposComboBox.setBounds(667, 56, 162, 18);
		RegistroEntradaSaidaPanel.add(TiposComboBox);

		JButton RegistrarButton = new JButton("Registrar entrada");
		ControlePortaria Controle = new ControlePortaria(RegistrarNomeText, RegistrarPlacaText, RegistrarVeiculoText,
				RegistrarDocumentoText, RegistrarDestinoText, TiposComboBox, TabelaPortaria, this);
		RegistrarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Controle.RegistrarEntrada();
			}
		});
		RegistrarButton.setBackground(new Color(220, 220, 220));
		RegistrarButton.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarButton.setBounds(864, 30, 142, 18);
		RegistroEntradaSaidaPanel.add(RegistrarButton);
		
	}

	public void encerrarRecursos() {
		if (leitorOcr != null) {
			leitorOcr.encerrar();
		} else if (webcam != null && webcam.isOpen()) {
			webcam.close();
		}
	}
}
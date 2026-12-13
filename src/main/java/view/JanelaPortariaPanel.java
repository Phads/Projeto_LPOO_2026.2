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
import javax.swing.SwingConstants;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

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
	private ConsultasPortaria Consultas = new ConsultasPortaria();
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
		CameraPanel.setBounds(10, 10, 677, 252);
		Panel.add(CameraPanel);
		CameraPanel.setLayout(new java.awt.BorderLayout());

		JPanel BarraSuperiorCam = new JPanel(new java.awt.BorderLayout());
		BarraSuperiorCam.setBackground(new Color(20, 20, 20));

		JLabel CameraAtualLabel = new JLabel("Câmera 01 - Entrada principal");
		CameraAtualLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
		CameraAtualLabel.setForeground(new Color(220, 220, 220));
		BarraSuperiorCam.add(CameraAtualLabel, java.awt.BorderLayout.WEST);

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
				SwingUtilities.invokeLater(() -> {
					RegistrarPlacaText.setText(placaDetectada);
					Consultas.ConsultarPlaca(RegistrarNomeText, RegistrarPlacaText, RegistrarVeiculoText,
							RegistrarDocumentoText, TiposComboBox, this);
				});

			});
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
							Consultas.ConsultarPlaca(RegistrarNomeText, RegistrarPlacaText, RegistrarVeiculoText,
									RegistrarDocumentoText, TiposComboBox, JanelaPortariaPanel.this);

							JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
									"Foto capturada e salva como: " + nomeArquivo + "\nPlaca detectada: " + placaLida);
						} else {
							JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "Foto capturada e salva como: "
									+ nomeArquivo + "\nNão foi possível identificar uma placa válida.");
						}

					} catch (Exception ex) {
						JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
								"Erro ao salvar imagem: " + ex.getMessage());
					}
				} else {
					RegistrarPlacaText.setText("XYZ-9876");
					Consultas.ConsultarPlaca(RegistrarNomeText, RegistrarPlacaText, RegistrarVeiculoText,
							RegistrarDocumentoText, TiposComboBox, JanelaPortariaPanel.this);
					JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
							"Modo Simulação: Captura realizada!\nPlaca preenchida automaticamente.");
				}
			}
		});

		TabelaPortaria = new TabelaPortaria();
		Panel.add(TabelaPortaria.getTabelaPortariaScrollPane());

		JPanel RegistroEntradaSaidaPanel = new JPanel();
		RegistroEntradaSaidaPanel.setBackground(new Color(192, 192, 192));
		RegistroEntradaSaidaPanel.setBounds(697, 10, 563, 252);
		Panel.add(RegistroEntradaSaidaPanel);
		RegistroEntradaSaidaPanel.setLayout(null);

		JLabel RegistrarEntradaLabel = new JLabel("Novo Registro de Entrada");
		RegistrarEntradaLabel.setHorizontalAlignment(SwingConstants.CENTER);
		RegistrarEntradaLabel.setFont(new Font("Arial", Font.BOLD, 15));
		RegistrarEntradaLabel.setBounds(0, 0, 563, 18);
		RegistroEntradaSaidaPanel.add(RegistrarEntradaLabel);

		JLabel NomeEntradaLabel = new JLabel("Nome:");
		NomeEntradaLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		NomeEntradaLabel.setBounds(10, 63, 54, 12);
		RegistroEntradaSaidaPanel.add(NomeEntradaLabel);

		RegistrarNomeText = new JTextField();
		RegistrarNomeText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarNomeText.setBounds(79, 56, 156, 28);
		RegistroEntradaSaidaPanel.add(RegistrarNomeText);
		RegistrarNomeText.setColumns(10);

		JLabel RegistroPlacaLabel = new JLabel("Placa:");
		RegistroPlacaLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		RegistroPlacaLabel.setBounds(10, 113, 44, 12);
		RegistroEntradaSaidaPanel.add(RegistroPlacaLabel);

		RegistrarPlacaText = new JTextField();
		RegistrarPlacaText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarPlacaText.setColumns(10);
		RegistrarPlacaText.setBounds(79, 106, 156, 28);
		RegistroEntradaSaidaPanel.add(RegistrarPlacaText);
		RegistrarPlacaText.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Consultas.ConsultarPlaca(RegistrarNomeText, RegistrarPlacaText, RegistrarVeiculoText,
						RegistrarDocumentoText, TiposComboBox, JanelaPortariaPanel.this);
			}
		});

		JLabel VeiculosLabel = new JLabel("Veículo:");
		VeiculosLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		VeiculosLabel.setBounds(251, 63, 71, 12);
		RegistroEntradaSaidaPanel.add(VeiculosLabel);

		RegistrarVeiculoText = new JTextField();
		RegistrarVeiculoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarVeiculoText.setColumns(10);
		RegistrarVeiculoText.setBounds(314, 57, 223, 27);
		RegistroEntradaSaidaPanel.add(RegistrarVeiculoText);

		JLabel RegistroDocumentoLabel = new JLabel("Documento:");
		RegistroDocumentoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		RegistroDocumentoLabel.setBounds(251, 113, 97, 12);
		RegistroEntradaSaidaPanel.add(RegistroDocumentoLabel);

		RegistrarDocumentoText = new JTextField();
		RegistrarDocumentoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarDocumentoText.setColumns(10);
		RegistrarDocumentoText.setBounds(333, 106, 204, 28);
		RegistroEntradaSaidaPanel.add(RegistrarDocumentoText);
		RegistrarDocumentoText.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Consultas.ConsultarDocumento(RegistrarNomeText, RegistrarDocumentoText, JanelaPortariaPanel.this);
			}
		});

		RegistrarDestinoText = new JTextField();
		RegistrarDestinoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarDestinoText.setColumns(10);
		RegistrarDestinoText.setBounds(79, 155, 156, 27);
		RegistroEntradaSaidaPanel.add(RegistrarDestinoText);

		JLabel RegistroDestinoLabel = new JLabel("Destino:");
		RegistroDestinoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		RegistroDestinoLabel.setBounds(10, 161, 59, 12);
		RegistroEntradaSaidaPanel.add(RegistroDestinoLabel);
		add(Panel);

		JLabel RegistroTipoLabel = new JLabel("Tipo:");
		RegistroTipoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		RegistroTipoLabel.setBounds(251, 161, 71, 21);
		RegistroEntradaSaidaPanel.add(RegistroTipoLabel);

		TiposComboBox = new JComboBox<>();
		TiposComboBox
				.setModel(new DefaultComboBoxModel<>(new String[] { "Visitantes", "Entregador", "Veículo Terceiro" }));
		TiposComboBox.setFont(new Font("Arial", Font.PLAIN, 13));
		TiposComboBox.setBounds(314, 158, 223, 28);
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
		RegistrarButton.setBounds(172, 209, 223, 32);
		RegistroEntradaSaidaPanel.add(RegistrarButton);

		if (leitorOcr != null) {
			leitorOcr.iniciarLeitura();
		}

	}

	public void encerrarRecursos() {
		if (leitorOcr != null) {
			leitorOcr.encerrar();
		} else if (webcam != null && webcam.isOpen()) {
			webcam.close();
		}
	}
}
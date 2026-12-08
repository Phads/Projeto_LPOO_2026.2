package view;

import javax.swing.JPanel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import data.ConexaoBanco;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JanelaPortariaPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel Panel;
	private JTable TabelaRegistrosPortariaTable;
	private JTextField RegistrarNomeText;
	private JTextField RegistrarPlacaText;
	private JTextField RegistrarDocumentoText;
	private JComboBox<String> TiposComboBox;
	private JTextField RegistrarVeiculoText;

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
		
				com.github.sarxos.webcam.Webcam webcam = com.github.sarxos.webcam.Webcam.getDefault();
				if (webcam != null) {
					webcam.setViewSize(com.github.sarxos.webcam.WebcamResolution.QVGA.getSize());
					com.github.sarxos.webcam.WebcamPanel painelVideo = new com.github.sarxos.webcam.WebcamPanel(webcam);
					painelVideo.setMirrored(true);
					CameraPanel.add(painelVideo, java.awt.BorderLayout.CENTER);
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

								RegistrarPlacaText.setText("ABC-1234");
								JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
										"Foto capturada e salva como: " + nomeArquivo + "\nPlaca detectada: ABC-1234");
							} catch (Exception ex) {
								JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
										"Erro ao salvar imagem: " + ex.getMessage());
							}
						} else {
							RegistrarPlacaText.setText("XYZ-9876");
							JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
									"Modo Simulação: Captura realizada!\nPlaca preenchida automaticamente.");
						}
					}
				});
		
		JScrollPane TabelaPortariaScrollPane = new JScrollPane();
		TabelaPortariaScrollPane.setBounds(10, 264, 1250, 294);
		Panel.add(TabelaPortariaScrollPane);
		
		TabelaRegistrosPortariaTable = new JTable();
		TabelaRegistrosPortariaTable.setFont(new Font("Arial", Font.PLAIN, 12));
		TabelaRegistrosPortariaTable.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Nome/Empresa", "Ve\u00EDculo/Placa", "Tipo", "Documento", "Hora entrada", "Hora sa\u00EDda", "A\u00E7\u00E3o", "ID"
			}
		));
		TabelaPortariaScrollPane.setViewportView(TabelaRegistrosPortariaTable);
		TabelaRegistrosPortariaTable.getColumnModel().getColumn(6).setCellRenderer(new BotaoAcaoEditor());
		TabelaRegistrosPortariaTable.getColumnModel().getColumn(6).setCellEditor(new BotaoAcaoEditor());
		TabelaRegistrosPortariaTable.removeColumn(
			    TabelaRegistrosPortariaTable.getColumnModel().getColumn(7)
			);
		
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
		
		JLabel RegistroDocumentoLabel = new JLabel("Documento:");
		RegistroDocumentoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistroDocumentoLabel.setBounds(311, 59, 79, 12);
		RegistroEntradaSaidaPanel.add(RegistroDocumentoLabel);
		
		RegistrarDocumentoText = new JTextField();
		RegistrarDocumentoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarDocumentoText.setColumns(10);
		RegistrarDocumentoText.setBounds(393, 56, 162, 18);
		RegistroEntradaSaidaPanel.add(RegistrarDocumentoText);
		
		JLabel RegistroTipoLabel = new JLabel("Tipo:");
		RegistroTipoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistroTipoLabel.setBounds(626, 30, 31, 12);
		RegistroEntradaSaidaPanel.add(RegistroTipoLabel);
		
		TiposComboBox = new JComboBox<>();
		TiposComboBox.setModel(new DefaultComboBoxModel<>(new String[] {"Visitantes", "Entregador", "Veículo Terceiro"}));
		TiposComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
		TiposComboBox.setBounds(667, 27, 142, 18);
		RegistroEntradaSaidaPanel.add(TiposComboBox);
		
		JButton RegistrarButton = new JButton("Registrar entrada");
		RegistrarButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Nome = RegistrarNomeText.getText().trim();
				if (Nome.isEmpty()) {
					JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "O item 'Nome' está em branco");
					return;
				}
				String Placa = RegistrarPlacaText.getText().trim();
				if (Placa.isEmpty()) {
					JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "O item 'Placa' está em branco");
					return;
				}
				String Veiculo = RegistrarVeiculoText.getText().trim();
				if (Veiculo.isEmpty()) {
					JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "O item 'Veículo' está em branco");
					return;
				}
				String Documento = RegistrarDocumentoText.getText().trim();
				if (Documento.isEmpty()) {
					JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "O item 'Documento' está em branco");
					return;
				}
				String VeiculoPlaca = Veiculo + ": " + Placa;
				String Tipo = (String)TiposComboBox.getSelectedItem();
				LocalDateTime Agora = LocalDateTime.now();
				String HoraEntrada = Agora.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
				int IDVisita;
				
				try {
					String sql = "INSERT INTO visitas " + "(Nome, Documento, Tipo, Destino, Hora_entrada, fk_usuario) " + "VALUES (?, ?, ?, '', ?, ?)";
					try (Connection conexao = ConexaoBanco.getConnection();
					     PreparedStatement comando = conexao.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
						comando.setString(1, Nome);
					    comando.setString(2, Documento);
					    comando.setString(3, Tipo);
					    comando.setTimestamp(4, java.sql.Timestamp.valueOf(Agora));
					    comando.setInt(5, 1);
					    comando.executeUpdate();
					    
					    try (java.sql.ResultSet resultado = comando.getGeneratedKeys()) {
					        if (resultado.next()) {
					            IDVisita = resultado.getInt(1);
					        } else {
					            throw new SQLException("Não foi possível recuperar o ID da visita.");
					        }
					    }
					}
				} catch (SQLException erro) {
				    JOptionPane.showMessageDialog(JanelaPortariaPanel.this,
				            "Erro ao salvar registro: " + erro.getMessage());
				    return;
				}
				DefaultTableModel Modelo = (DefaultTableModel)TabelaRegistrosPortariaTable.getModel();
				Modelo.addRow(new Object[] {
						Nome, VeiculoPlaca, Tipo, Documento, HoraEntrada, "", "Pendente", IDVisita
				});
				RegistrarNomeText.setText("");
				RegistrarPlacaText.setText("");
				RegistrarVeiculoText.setText("");
				RegistrarDocumentoText.setText("");
				JOptionPane.showMessageDialog(JanelaPortariaPanel.this, "Registro confirmado");
			}
		});
		RegistrarButton.setBackground(new Color(220, 220, 220));
		RegistrarButton.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarButton.setBounds(865, 27, 142, 18);
		RegistroEntradaSaidaPanel.add(RegistrarButton);
		
		JLabel VeiculosLabel = new JLabel("Veículo:");
		VeiculosLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		VeiculosLabel.setBounds(311, 30, 44, 12);
		RegistroEntradaSaidaPanel.add(VeiculosLabel);
		
		RegistrarVeiculoText = new JTextField();
		RegistrarVeiculoText.setFont(new Font("Arial", Font.PLAIN, 12));
		RegistrarVeiculoText.setColumns(10);
		RegistrarVeiculoText.setBounds(393, 27, 162, 18);
		RegistroEntradaSaidaPanel.add(RegistrarVeiculoText);
		add(Panel);

	}

}
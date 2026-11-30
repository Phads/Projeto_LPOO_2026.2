package view;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class CadastroViaturaPanel extends JPanel {
	private JTable table;
    public CadastroViaturaPanel(){
        setBackground(new Color(227, 227, 227));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        setLayout(null);
        JLabel lblTitulo = new JLabel("Cadastro de Viaturas");
        lblTitulo.setBounds(10, 11, 199, 24);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(lblTitulo);
        JLabel lblModelo = new JLabel("Modelo do Veículo:");
        lblModelo.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblModelo.setBounds(10, 53, 109, 14);
        lblModelo.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(lblModelo);
        JTextField txtModelo = new JTextField();
        txtModelo.setBounds(129, 46, 199, 30);
        txtModelo.setFont(new Font("Arial", Font.PLAIN, 14));
        add(txtModelo);
        JLabel lblPlaca = new JLabel("Placa:");
        lblPlaca.setFont(new Font("Tahoma", Font.PLAIN, 13));
        lblPlaca.setBounds(350, 53, 52, 14);
        lblPlaca.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(lblPlaca);
        JTextField txtPlaca = new JTextField();
        txtPlaca.setBounds(412, 46, 217, 30);
        txtPlaca.setMaximumSize(new Dimension(400, 35));
        add(txtPlaca);
        JLabel lblStatus = new JLabel("Status Inicial:");
        lblStatus.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblStatus.setBounds(674, 54, 72, 14);
        lblStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(lblStatus);
        JComboBox<String> cbStatus = new JComboBox<>(new String[]{"Na base", "Em rota", "Manutenção"});
        cbStatus.setBounds(768, 46, 190, 30);
        cbStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(cbStatus);
        JButton btnSalvar = new JButton("Salvar Viatura");
        btnSalvar.setBackground(new Color(15, 43, 105));
        btnSalvar.setForeground(Color.WHITE);
        JButton btnCancelar = new JButton("Cancelar");
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        painelBotoes.setBounds(10, 93, 1180, 30);
        painelBotoes.setBackground(new Color(227, 227, 227));
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);
        painelBotoes.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(painelBotoes);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 134, 951, 435);
        add(scrollPane);
        
        table = new JTable();
        table.setModel(new DefaultTableModel(
        	new Object[][] {
        	},
        	new String[] {
        		"Modelo", "Placa", "Capacidade", "Status"
        	}
        ));
        scrollPane.setViewportView(table);
        btnCancelar.addActionListener(e -> {
            txtModelo.setText("");
            txtPlaca.setText("");
            cbStatus.setSelectedIndex(0);
        });
        btnSalvar.addActionListener(e -> {
            String modelo = txtModelo.getText().trim();
            String placa = txtPlaca.getText().trim();
            String status = cbStatus.getSelectedItem().toString();
            if(modelo.isEmpty() || placa.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o modelo e a placa da viatura!");
                return;
            }
            JOptionPane.showMessageDialog(this,"Viatura cadastrada!\nModelo: " + modelo + "\nPlaca: " + placa + "\nStatus: " + status);
            txtModelo.setText("");
            txtPlaca.setText("");
            cbStatus.setSelectedIndex(0);


        });




    }
}

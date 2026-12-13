package view;

import repository.VisitasRepository;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JPanel;

public class ConsultasPortaria {

	private VisitasRepository RepositorioVisitas = new VisitasRepository();
	private String UltimaPlacaConsultada = "";
	private String UltimoDocumentoConsultado = "";

	private String TextoDeExibicao(String Texto) {
		if (Texto == null || Texto.trim().isEmpty()) {
			return "";
		}
		String[] Palavras = Texto.toLowerCase().split(" ");
		StringBuilder Resultado = new StringBuilder();
		for (String Palavra : Palavras) {
			if (Palavra.isEmpty()) {
				continue;
			}
			if (Resultado.length() > 0) {
				Resultado.append(" ");
			}
			Resultado.append(Palavra.substring(0, 1).toUpperCase()).append(Palavra.substring(1));
		}
		return Resultado.toString();
	}

	public void ConsultarPlaca(JTextField Nome, JTextField Placa, JTextField Veiculo, JTextField Documento,
			JComboBox<String> Tipo, JPanel Janela) {
		String PlacaConsultada = Placa.getText().trim().replaceAll("\\s+", "").toUpperCase();
		if (PlacaConsultada.isEmpty()) {
			UltimaPlacaConsultada = "";
			return;
		}
		if (PlacaConsultada.equals(UltimaPlacaConsultada)) {
			return;
		}
		UltimaPlacaConsultada = PlacaConsultada;
		try {
			String[] Dados = RepositorioVisitas.BuscarDadosPorPlaca(PlacaConsultada);
			if (Dados == null) {
				return;
			}
			int Resposta = JOptionPane.showConfirmDialog(Janela,
					"Encontramos um registro anterior para esta placa. Deseja preencher os dados automaticamente?",
					"Registro encontrado", JOptionPane.YES_NO_OPTION);
			if (Resposta == JOptionPane.YES_OPTION) {
				Nome.setText(TextoDeExibicao(Dados[0]));
				Veiculo.setText(TextoDeExibicao(Dados[1]));
				Documento.setText(Dados[2]);
				Tipo.setSelectedItem(Dados[3]);
			}
		} catch (SQLException Erro) {
			JOptionPane.showMessageDialog(Janela, "Erro ao consultar a placa no banco de dados: " + Erro.getMessage());
		}
	}

	public void ConsultarDocumento(JTextField Nome, JTextField Documento, JPanel Janela) {
		String DocumentoConsultado = Documento.getText().trim().replaceAll("[.\\-/\\s]", "").toUpperCase();
		if (DocumentoConsultado.isEmpty()) {
			UltimoDocumentoConsultado = "";
			return;
		}
		if (DocumentoConsultado.equals(UltimoDocumentoConsultado)) {
			return;
		}
		UltimoDocumentoConsultado = DocumentoConsultado;
		try {
			String NomeEncontrado = RepositorioVisitas.BuscaNomePorDocumento(DocumentoConsultado);
			if (NomeEncontrado == null) {
				return;
			}
			int Resposta = JOptionPane.showConfirmDialog(Janela,
					"Encontramos um registro anterior para este documento. Deseja preencher o nome automaticamente?",
					"Registro encontrado", JOptionPane.YES_NO_OPTION);
			if (Resposta == JOptionPane.YES_OPTION) {
				Nome.setText(TextoDeExibicao(NomeEncontrado));
			}
		} catch (SQLException Erro) {
			JOptionPane.showMessageDialog(Janela,
					"Erro ao consultar o documento no banco de dados: " + Erro.getMessage());
		}
	}

}

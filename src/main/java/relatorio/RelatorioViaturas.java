package relatorio;

import java.awt.Color;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import model.Viatura;

public class RelatorioViaturas {
	
	  public static void gerarPDF(List<Viatura> viaturas, String caminho) throws Exception {
		  Document documento = new Document(PageSize.A4);
		   PdfWriter writer = PdfWriter.getInstance(documento, new FileOutputStream(caminho));
		   writer.setPageEvent(new Rodape());
		   documento.setMargins(36, 36, 36, 50);
		   documento.open();
		   Font titulo = new Font(Font.HELVETICA, 18, Font.BOLD, new Color(36, 70, 107));
		   Font fontesubtitulo = new Font( Font.HELVETICA, 9, Font.NORMAL, Color.GRAY);
		   Font texto = new Font(Font.HELVETICA, 8, Font.NORMAL, Color.BLACK);
		   Font cabecalhoTabela = new Font(Font.HELVETICA, 8, Font.BOLD, Color.BLACK);
		   Font identificacaoFonte = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.GRAY);
		   Paragraph cabecalho = new Paragraph("SEPDEC", titulo);
		   cabecalho.setAlignment(Element.ALIGN_CENTER);
		   documento.add(cabecalho);
		   Paragraph subtitulo = new Paragraph("RELATÓRIO DE CONTROLE DE VIATURAS", fontesubtitulo);
		   subtitulo.setAlignment(Element.ALIGN_CENTER);
		   documento.add(subtitulo);
		   Paragraph identificacao = new Paragraph("Secretaria Executiva de Proteção e Defesa Civil", identificacaoFonte);
		   identificacao.setAlignment(Element.ALIGN_CENTER);
		   documento.add(identificacao);
	       documento.add(new Paragraph(" "));
	       documento.add(new Paragraph("Data de geração: " + java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),texto));
	       documento.add(new Paragraph(" "));
	       PdfPTable tabela = new PdfPTable(6);
	       tabela.setWidthPercentage(100);

	       tabela.setWidths(new float[] {
	           0.6f, 1.5f, 1.1f, 1.7f, 1.5f, 1.7f
	       });
	       tabela.addCell(new Phrase("Veiculo", cabecalhoTabela));
	       tabela.addCell(new Phrase("Placa", cabecalhoTabela));
	       tabela.addCell(new Phrase("Status", cabecalhoTabela));
	       tabela.addCell(new Phrase("Motorista", cabecalhoTabela));
	       tabela.addCell(new Phrase("Destino", cabecalhoTabela));
	       tabela.addCell(new Phrase("Saida", cabecalhoTabela));
	       
	       for (Viatura viatura : viaturas) {

	            tabela.addCell(viatura.getVeiculo());
	            tabela.addCell(viatura.getPlaca());
	            tabela.addCell(viatura.getStatus());
	            
	            String motorista = viatura.getNomeMotorista() != null
	                    ? viatura.getNomeMotorista()
	                    : "-";

	            String destino = viatura.getDestino() != null
	                    ? viatura.getDestino()
	                    : "-";

	            String saida = viatura.getHoraSaida() != null
	                    ? viatura.getHoraSaida().format(
	                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
	                    : "-";

	            tabela.addCell(motorista);
	            tabela.addCell(destino);
	            tabela.addCell(saida);
	        }

	        documento.add(tabela);

	        documento.close();
	    }
	  

}

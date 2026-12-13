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
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.PdfPTable;

import model.Usuario;


public class RelatorioUsuarios {
	  
	public static void gerarPDF(List<Usuario> usuarios , String caminho) throws Exception {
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
	 	   Paragraph subtitulo = new Paragraph("RELATÓRIO DE USUÁRIOS DO SISTEMA", fontesubtitulo);
	 	   subtitulo.setAlignment(Element.ALIGN_CENTER);
	 	   documento.add(subtitulo);
	 	   Paragraph identificacao = new Paragraph("Secretaria Executiva de Proteção e Defesa Civil", identificacaoFonte);
	 	   identificacao.setAlignment(Element.ALIGN_CENTER);
	 	   documento.add(identificacao);
	        documento.add(new Paragraph(" "));
	        documento.add(new Paragraph("Data de geração: " +java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy") ),texto));
	        documento.add(new Paragraph(" "));
	        PdfPTable tabela = new PdfPTable(4);
	        tabela.setWidthPercentage(100);
	        tabela.addCell(new Phrase("Nome", cabecalhoTabela));
	        tabela.addCell(new Phrase("Login", cabecalhoTabela));
	        tabela.addCell(new Phrase("Perfil de acesso",cabecalhoTabela));
	        tabela.addCell(new Phrase("Status", cabecalhoTabela));
	        
	        for (Usuario usuario : usuarios) {
	            tabela.addCell(usuario.getNome());
	            tabela.addCell(usuario.getLogin());
	            tabela.addCell(usuario.getRole());
	            tabela.addCell(usuario.getStatus());
	        }
	        documento.add(tabela);
	        documento.close();
	    }
		
	


}

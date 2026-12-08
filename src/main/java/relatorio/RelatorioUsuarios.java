package relatorio;

import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.lowagie.text.Document;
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
	        PdfWriter.getInstance(documento,new FileOutputStream(caminho));
	        documento.open();
	        Font titulo = new Font(Font.HELVETICA, 18, Font.BOLD);
	        Font texto = new Font(Font.HELVETICA, 10);
	        Font cabecalhoTabela = new Font(Font.HELVETICA, 10, Font.BOLD);
	        Paragraph cabecalho = new Paragraph("Relatório de Usuários - SEPDEC",titulo);
	        cabecalho.setAlignment(Paragraph.ALIGN_CENTER);
	        documento.add(cabecalho);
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

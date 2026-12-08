package relatorio;

import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import model.SolicitacaoChave;

public class RelatorioChaves {
	
   public static void gerarPDF(List<SolicitacaoChave> solicitacoes, String caminho) throws Exception {
   
	   Document documento = new Document(PageSize.A4);
	   PdfWriter.getInstance(documento,new FileOutputStream(caminho));
	   documento.open();
       Font titulo = new Font(Font.HELVETICA, 18, Font.BOLD);
       Font texto = new Font(Font.HELVETICA, 10);
       Font cabecalhoTabela = new Font(Font.HELVETICA, 10, Font.BOLD);
       Paragraph cabecalho = new Paragraph("Relatório de Controle de Chaves - SEPDEC", titulo);
       cabecalho.setAlignment(Paragraph.ALIGN_CENTER);
       documento.add(cabecalho);
       documento.add(new Paragraph(" "));
       documento.add(new Paragraph("Data de geração: " + java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),texto));
       documento.add(new Paragraph(" "));
       PdfPTable tabela = new PdfPTable(5);
       tabela.setWidthPercentage(100);
       tabela.addCell(new Phrase("Sala", cabecalhoTabela));
       tabela.addCell(new Phrase("Setor", cabecalhoTabela));
       tabela.addCell(new Phrase("Status", cabecalhoTabela));
       tabela.addCell(new Phrase("Responsável Atual", cabecalhoTabela));
       tabela.addCell(new Phrase("Hora da retirada", cabecalhoTabela));
       DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
       
       for (SolicitacaoChave solicitacao : solicitacoes) {

           tabela.addCell(solicitacao.getChave().getSala());
           tabela.addCell(solicitacao.getChave().getSetor());
           tabela.addCell(solicitacao.getChave().getStatus());
           String responsavel = "";
           if (solicitacao.getUsuario() != null) {
               responsavel = solicitacao.getUsuario().getNome();
           }
           tabela.addCell(responsavel);
           String hora = "";
           if (solicitacao.getHoraRetirada() != null) {
               hora = solicitacao.getHoraRetirada().format(formatoHora);
           }
           tabela.addCell(hora);
       }
       documento.add(tabela);
       documento.close();
   }
   
   
   }




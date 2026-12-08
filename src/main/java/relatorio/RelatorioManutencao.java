package relatorio;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import model.Manutencao;

public class RelatorioManutencao {
	
	 public static void gerarPDF(List<Manutencao> manutencoes, String caminho) throws Exception {
	        Document documento = new Document(PageSize.A4.rotate());
	        PdfWriter.getInstance(documento, new FileOutputStream(caminho));
	        documento.open();
	        Font titulo = new Font(Font.HELVETICA, 18, Font.BOLD);
	        Font texto = new Font(Font.HELVETICA, 8);
	        Font cabecalhoTabela = new Font(Font.HELVETICA, 8, Font.BOLD);
	        Paragraph cabecalho = new Paragraph("Relatório de Manutenção de Viaturas - SEPDEC", titulo);
	        cabecalho.setAlignment(Paragraph.ALIGN_CENTER);
	        documento.add(cabecalho);
	        documento.add(new Paragraph(" "));
	        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	        documento.add(new Paragraph("Data de geração: " + LocalDate.now().format(formatoData), texto));
	        documento.add(new Paragraph(" "));
	        PdfPTable tabela = new PdfPTable(8);
	        tabela.setWidthPercentage(100);
	        tabela.setWidths(new float[] { 1.2f, 1.1f, 1.2f, 1.5f, 2.5f, 1.5f, 1.5f, 1.2f });

	    
	        tabela.addCell(new Phrase("Viatura", cabecalhoTabela));
	        tabela.addCell(new Phrase("Placa", cabecalhoTabela));
	        tabela.addCell(new Phrase("Tipo", cabecalhoTabela));
	        tabela.addCell(new Phrase("Oficina", cabecalhoTabela));
	        tabela.addCell(new Phrase("Descrição", cabecalhoTabela));
	        tabela.addCell(new Phrase("Data de entrada", cabecalhoTabela));
	        tabela.addCell(new Phrase("Data de conclusão", cabecalhoTabela));
	        tabela.addCell(new Phrase("Status", cabecalhoTabela));

	        for (Manutencao manutencao : manutencoes) {

	            tabela.addCell(manutencao.getViatura() != null? manutencao.getViatura().getVeiculo(): "");
	            tabela.addCell(manutencao.getViatura() != null? manutencao.getViatura().getPlaca(): "");
	            tabela.addCell(manutencao.getTipo() != null ? manutencao.getTipo() : "");
	            tabela.addCell(manutencao.getOficina() != null ? manutencao.getOficina() : "");
	            tabela.addCell(manutencao.getDescricao() != null ? manutencao.getDescricao() : "");
	            String dataEntrada = "";
	            if (manutencao.getDataEntrada() != null) {
	                dataEntrada = manutencao.getDataEntrada().format(formatoDataHora);
	            }
	            tabela.addCell(dataEntrada);
	            String dataConclusao = "";
	            if (manutencao.getDataConclusao() != null) {
	                dataConclusao = manutencao.getDataConclusao().format(formatoDataHora);
	            }
	            tabela.addCell(dataConclusao);
	            tabela.addCell(manutencao.getStatus() != null ? manutencao.getStatus() : "");
	        }
	        documento.add(tabela);
	        documento.close();
	    }

}

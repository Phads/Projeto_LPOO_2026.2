package relatorio;

import java.awt.Color;

import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;

public class Rodape extends PdfPageEventHelper {
	
	 private Font fonteRodape = new Font(Font.HELVETICA, 8, Font.NORMAL, Color.GRAY);
	 
	  @Override
	    public void onEndPage(PdfWriter writer, com.lowagie.text.Document documento) {

	        PdfContentByte canvas = writer.getDirectContent();
	        Phrase texto = new Phrase("SEPDEC - Sistema de Logística e Controle da Defesa Civil",fonteRodape);
	        Phrase pagina = new Phrase("Página " + writer.getPageNumber(),fonteRodape);
	        float esquerda = documento.left();
	        float direita = documento.right();
	        float rodape = documento.bottom() - 20;
	        canvas.moveTo(esquerda, rodape + 12);
	        canvas.lineTo(direita, rodape + 12);
	        canvas.setColorStroke(new Color(36, 70, 107));
	        canvas.stroke();
	        com.lowagie.text.pdf.ColumnText.showTextAligned(
	            canvas,
	            Element.ALIGN_LEFT,
	            texto,
	            esquerda,
	            rodape,
	            0
	        );
	        com.lowagie.text.pdf.ColumnText.showTextAligned(
	            canvas,
	            Element.ALIGN_RIGHT,
	            pagina,
	            direita,
	            rodape,
	            0
	        );
	    }

	

}

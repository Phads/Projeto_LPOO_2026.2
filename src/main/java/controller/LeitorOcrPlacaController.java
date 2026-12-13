package controller;

import java.awt.image.BufferedImage;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

import com.github.sarxos.webcam.Webcam;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class LeitorOcrPlacaController {
	
	private final Webcam webcam;
	private final Consumer<String> DetectarPlaca;
	private final Object lockCamera = new Object();
	private final AtomicBoolean lendoAgora = new AtomicBoolean(false);
	
	private Tesseract tesseract;
	private ScheduledExecutorService scheduler;
	private volatile boolean rodando= false;

	public LeitorOcrPlacaController(Webcam webcam, Consumer<String> DetectarPlaca) {
		this.webcam = webcam;
		this.DetectarPlaca = DetectarPlaca;
		inicializarTesseract();
	
	}
	
	private void inicializarTesseract() {
		tesseract = new Tesseract();
		tesseract.setDatapath("tessdata");
		tesseract.setLanguage("eng");
		tesseract.setVariable("tessedit_char_whitelist", "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
		tesseract.setVariable("tessedit_pageseg_mode", "6");
	}
	
	public void iniciarLeitura() {
		if (rodando) {
			return;
		}
		
		rodando = true;
		scheduler = Executors.newSingleThreadScheduledExecutor();
		
		scheduler.scheduleWithFixedDelay(() -> {
			if (!rodando) {
				return;
			}
			
			if (!lendoAgora.compareAndSet(false, true)) {
				return;
			}
			
			try {
				BufferedImage foto = capturarImagem();
				if (foto == null) {
					return;
				}
				String bruto = tesseract.doOCR(foto);
				String placa = normalizarPlaca(bruto);
				
				if (formatoPlacaValido(placa) && DetectarPlaca != null) {
					DetectarPlaca.accept(placa);
				}
			} catch (TesseractException e) {
				System.out.println("Frame sem leitura valida: " + e.getMessage());
			
			} catch (Exception e) {
				System.out.println("Erro na leitura da placa: " + e.getMessage());
			
			} finally {
				lendoAgora.set(false);
			}
			
		}, 500, 700, TimeUnit.MILLISECONDS);
	
	}
	
	private BufferedImage capturarImagem() {
		synchronized (lockCamera) {
			if (!rodando || webcam == null || !webcam.isOpen()) {
				
			}
			return webcam.getImage();
			
		}
	}
	private String normalizarPlaca(String texto) {
		if (texto == null) {
			return "";
		}
		return texto.toUpperCase().replaceAll("[^A-Z0-9]", "").trim();
	}
	
	private boolean formatoPlacaValido(String placa) {
		if (placa == null) {
			return false;
		}
		return placa.matches("[A-Z]{3}[0-9]{4}") || placa.matches("[A-Z]{3}[0-9][A-Z][0-9]{2}");
		
	}
	
	public void encerrar() {
		rodando = false;
		if (scheduler != null) {
			scheduler.shutdownNow();
		}
		synchronized (lockCamera) {
			if (webcam != null && webcam.isOpen()) {
				webcam.close();
			}
		}
	}
	
	public String lerPlacaDeImagem(BufferedImage imagem) {
		if (imagem == null || tesseract == null) {
			return "";
		}
		try {
			String placa = normalizarPlaca(tesseract.doOCR(imagem));
			return formatoPlacaValido(placa) ? placa : "";
		} catch (Exception e) {
			return "";
		}
	}


}

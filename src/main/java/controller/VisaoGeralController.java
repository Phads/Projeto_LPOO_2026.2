package controller;

import java.util.List;

import model.AtividadeRecente;
import model.ResumoVisaoGeral;
import repository.VisaoGeralRepository;

public class VisaoGeralController {
	private VisaoGeralRepository repository;

	public VisaoGeralController() {
		this.repository = new VisaoGeralRepository();	
	}
	
	public ResumoVisaoGeral buscarResumo() {
		return repository.buscarResumo();
	}
	
	public List<AtividadeRecente> listarAtividadesRecentes() {
		return repository.listarAtividadesRecentes();
	}
}

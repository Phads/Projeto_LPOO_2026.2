package controller;

import java.time.LocalDateTime;
import java.util.List;

import exception.ManutencaoException;
import model.Manutencao;
import model.Viatura;
import repository.ManutencaoRepository;
import repository.ViaturaRepository;

public class ManutencaoController {
	private ManutencaoRepository manutencaoRepository = new ManutencaoRepository();
	private ViaturaRepository viaturaRepository = new ViaturaRepository();

	public void cadastrarManutencao(Viatura viatura, String tipo, String oficina, String descricao) {
		if (viatura == null) {
			throw new ManutencaoException("Selecione uma viatura");
		}
		if (!"Na Base".equalsIgnoreCase(viatura.getStatus())) {
		    throw new ManutencaoException("A viatura precisa estar na base para ir para manutenção.");
		}
		
		if (viatura.getStatus().equalsIgnoreCase("Manutenção")) {
			throw new ManutencaoException("Esta viatura já esta em manunteção!");
		}

		if (tipo == null || tipo.trim().isEmpty()) {
			throw new ManutencaoException("Selecione o tipo de manutenção!");
		}

		if (oficina == null || oficina.trim().isEmpty()) {
			throw new ManutencaoException("Informe a oficina responsável!");
		}

		if (descricao == null || descricao.trim().isEmpty()) {
			throw new ManutencaoException("Informe o motivo ou a descrição do serviço!");
		}

		Manutencao manutencao = new Manutencao(viatura, tipo.trim(), oficina.trim(), descricao.trim(),
				LocalDateTime.now(), "Em andamento");

		manutencaoRepository.cadastrarManutencao(manutencao);

		viatura.setStatus("Manutenção");
		viaturaRepository.atualizarViatura(viatura);
	}

	public List<Manutencao> listarManutencoes() {
		return manutencaoRepository.listarManutencoes();
	}
	
	public void concluirManutencao(Manutencao manutencao) {
		if (manutencao == null) {
			throw new ManutencaoException("Selecione uma manutenção na tabela");
		}
		
		if (manutencao.getStatus() != null && manutencao.getStatus().equalsIgnoreCase("Concluída")) {
			throw new ManutencaoException("Esta manutenção já foi concluida!");
		}
		
		manutencaoRepository.concluirManutencao(manutencao.getIdManutencao(), LocalDateTime.now());
		
		manutencao.getViatura().setStatus("Na Base");
		viaturaRepository.atualizarViatura(manutencao.getViatura());
	}
	
}

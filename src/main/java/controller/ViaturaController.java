package controller;

import repository.ViaturaRepository;
import java.util.List;
import exception.ViaturaException;
import model.Viatura;

public class ViaturaController {

	private ViaturaRepository repository;
	
	public ViaturaController() {
		this.repository = new ViaturaRepository();
	}
	
	public void cadastrarViatura(Viatura viatura) {
		validarViatura(viatura);
		validarStatus(viatura.getStatus());
		if (viatura.getStatus() == null || viatura.getStatus().trim().isEmpty()) {
		    viatura.setStatus("Na Base");
		}
		repository.cadastrarViatura(viatura);
	}
	
	public Viatura buscarPorId(int id) {
		if (id <= 0) {
			throw new ViaturaException("Identificador da viatura inválido!");
		}
		return repository.buscarporId(id);
	}
	
	public List<Viatura> listarViaturas() {
		return repository.listarViaturas();
	}
	
	public void atualizarViatura(Viatura viatura) {
		validarViatura(viatura);
		if (viatura.getIdViatura() <= 0) {
			throw new ViaturaException("Identificador da viatura inválido!");
		}
		validarStatus(viatura.getStatus());
		repository.atualizarViatura(viatura);
	}
	public void excluirViatura(int id) {
		if (id <= 0) {
			throw new ViaturaException("Identificador da viatura inválido!");
		}
		repository.excluirViatura(id);
	}
	
	private void validarViatura(Viatura viatura) {
        if (viatura == null) {
            throw new ViaturaException("A viatura não pode ser nula!");
        }
        if (viatura.getVeiculo() == null || viatura.getVeiculo().trim().isEmpty()) {
            throw new ViaturaException("Informe o modelo do veículo!");
        }
        if (viatura.getPlaca() == null || viatura.getPlaca().trim().isEmpty()) {
            throw new ViaturaException("Informe a placa da viatura!");
        }
        if (viatura.getStatus() == null || viatura.getStatus().trim().isEmpty()) {
            throw new ViaturaException("Informe o status da viatura!");
        }
    }
	
	private void validarStatus(String status) {
		if(!status.equalsIgnoreCase("Na Base") && !status.equalsIgnoreCase("Em rota") && !status.equalsIgnoreCase("Manutenção")) {
			throw new ViaturaException("Status da viatura inválido!");
		}
	}
	
	public void registrarSaida(int idViatura, int idUsuario, String destino) {
		repository.registrarSaida(idViatura, idUsuario, destino);
	}

	public void registrarRetorno(int idViatura) {
		repository.registrarRetorno(idViatura);
	}
}

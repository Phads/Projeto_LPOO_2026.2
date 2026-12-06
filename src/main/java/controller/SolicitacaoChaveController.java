package controller;

import java.util.List;

import exception.SolicitacaoChaveException;
import model.SolicitacaoChave;
import repository.SolicitacaochaveRepository;

public class SolicitacaoChaveController {
	
	private SolicitacaochaveRepository repository;	
	
	public SolicitacaoChaveController() {
	        this.repository = new SolicitacaochaveRepository();
	    }

	public void cadastrarSolicitacao(SolicitacaoChave solicitacao) {
         validarSolicitacao(solicitacao);
	        repository.cadastrarSolicitacao(solicitacao);
	    }
	
	public SolicitacaoChave buscarPorId(int id) {
	        if (id <= 0) {
	            throw new SolicitacaoChaveException("ID da solicitação inválido!");
	        }
	        return repository.buscarPorId(id);
	    }
	
	 public List<SolicitacaoChave> listarTodas() {
	        return repository.listartodas();
	    }
	 
	 public void finalizarSolicitacao(int id,int idUsuario) {
		 if (id <= 0 || idUsuario <= 0) {
		        throw new SolicitacaoChaveException(
		            "ID da solicitação ou usuário inválido!"
		        );
		    }
		    repository.finalizarSolicitacao(id, idUsuario);

	    }
	 
	 public void marcarPerdida(int idSolicitacao) {
	        if (idSolicitacao <= 0) {
	            throw new SolicitacaoChaveException("ID da solicitação inválido!");
	        }
	        repository.marcarPerdida(idSolicitacao);
	    }
	 
	public List<SolicitacaoChave> listarEstadoChaves() {
		    return repository.listarEstadoChaves();
		}
	  
	private void validarSolicitacao(SolicitacaoChave solicitacao) {
	        if (solicitacao == null) {
	            throw new SolicitacaoChaveException("A solicitação não pode ser nula!");
	        }
	        if (solicitacao.getUsuario() == null
	                || solicitacao.getUsuario().getIdUsuario() <= 0) {
	            throw new SolicitacaoChaveException("Selecione um usuário válido!");
	        }
	        if (solicitacao.getChave() == null
	                || solicitacao.getChave().getId() <= 0) {
	            throw new SolicitacaoChaveException("Selecione uma chave válida!");
	        }
	        if (solicitacao.getHoraRetirada() == null) {
	            throw new SolicitacaoChaveException("Informe o horário da retirada!");
	        }
	    }	

}

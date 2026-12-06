package controller;

import java.util.List;

import exception.ChaveException;
import model.Chave;
import repository.ChaveRepository;

public class ChaveController {

  private ChaveRepository repository;
  
  public ChaveController() {
      this.repository = new ChaveRepository();
  }
  
  public void cadastrarChave(Chave chave) {
      validarChave(chave);
      if (!chave.getStatus().equalsIgnoreCase("Disponivel")
              && !chave.getStatus().equalsIgnoreCase("Ocupada")
              && !chave.getStatus().equalsIgnoreCase("Perdida")
    	      && !chave.getStatus().equalsIgnoreCase("Inativa")) 
      { 
          throw new ChaveException("Status da chave inválido!");
      }
      repository.cadastrarChave(chave);
  }
 
  public Chave buscarPorId(int id) {
      if (id <= 0) {
          throw new ChaveException("ID da chave inválido!");
      }
      return repository.buscarporId(id);
  } 

  public List<Chave> listarTodas() {
      return repository.listarTodas();
  }
  
  public void atualizarChave(Chave chave) {
   validarChave(chave);
      if (chave.getId() <= 0) {
          throw new ChaveException("ID da chave inválido!");
      }
      if (!chave.getStatus().equalsIgnoreCase("Disponivel")
              && !chave.getStatus().equalsIgnoreCase("Ocupada")
              && !chave.getStatus().equalsIgnoreCase("Perdida")
              && !chave.getStatus().equalsIgnoreCase("Inativa")) {
          throw new ChaveException("Status da chave inválido!");
      }
      repository.atualizarChave(chave);
  }
  
  public void atualizarStatus(int idChave, String status) {
	    if (idChave <= 0) {
	        throw new ChaveException("ID da chave inválido!");
	    }
	    if (!"Perdida".equals(status) &&
	        !"Disponivel".equals(status)) {
	        throw new ChaveException("Status inválido!");
	    }
	    repository.atualizarStatus(idChave, status);
	}

  private void validarChave(Chave chave) {
      if (chave == null) {
          throw new ChaveException("A chave não pode ser nula!");
      }
      if (chave.getSala() == null || chave.getSala().trim().isEmpty()) {
          throw new ChaveException("Informe a sala da chave!");
      }
      if (chave.getSetor() == null || chave.getSetor().trim().isEmpty()) {
          throw new ChaveException("Informe o setor da chave!");
      }
      if (chave.getStatus() == null || chave.getStatus().trim().isEmpty()) {
          throw new ChaveException("Informe o status da chave!");
      }
  }
}

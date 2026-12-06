package exception;

public class ManutencaoException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ManutencaoException(String mensagem) {
		super(mensagem);
	}
	
	public ManutencaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}

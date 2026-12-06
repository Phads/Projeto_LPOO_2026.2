package exception;

public class ViaturaException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ViaturaException(String mensagem) {
		super(mensagem);
	}
	
	public ViaturaException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}

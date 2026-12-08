package exception;

public class VisaoGeralException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public VisaoGeralException(String mensagem) {
		super(mensagem);
	}
	
	public VisaoGeralException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}
}

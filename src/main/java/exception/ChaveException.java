package exception;

public class ChaveException  extends RuntimeException  {
	  
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ChaveException(String mensagem) {
	        super(mensagem);
	    }

     public ChaveException(String mensagem, Throwable causa) {
	        super(mensagem, causa);
	    }

}

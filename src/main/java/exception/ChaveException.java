package exception;

public class ChaveException  extends RuntimeException  {
	  
	public ChaveException(String mensagem) {
	        super(mensagem);
	    }

     public ChaveException(String mensagem, Throwable causa) {
	        super(mensagem, causa);
	    }

}

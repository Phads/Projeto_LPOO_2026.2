package exception;

public class SolicitacaoChaveException extends RuntimeException  {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SolicitacaoChaveException(String mensagem) {
        super(mensagem);
    }

    public SolicitacaoChaveException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }

}

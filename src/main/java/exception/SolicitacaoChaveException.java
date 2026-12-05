package exception;

public class SolicitacaoChaveException extends RuntimeException  {
    public SolicitacaoChaveException(String mensagem) {
        super(mensagem);
    }

    public SolicitacaoChaveException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }

}

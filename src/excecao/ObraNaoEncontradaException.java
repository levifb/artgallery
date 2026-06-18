package excecao;

public class ObraNaoEncontradaException extends Exception {
    private static final long serialVersionUID = 1L;

    public ObraNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}

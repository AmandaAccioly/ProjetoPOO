package src.modelo.excecao;

public class PessoaNaoEncontradaException extends Exception {
    public PessoaNaoEncontradaException() {
        super("Pessoa não encontrada.");
    }
}

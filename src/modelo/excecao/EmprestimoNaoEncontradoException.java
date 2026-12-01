package src.modelo.excecao;

public class EmprestimoNaoEncontradoException extends Exception{
    public EmprestimoNaoEncontradoException() {
        super("Empréstimo não encontrado.");
    }
}

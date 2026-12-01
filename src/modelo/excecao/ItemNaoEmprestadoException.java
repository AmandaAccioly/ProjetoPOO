package src.modelo.excecao;

public class ItemNaoEmprestadoException extends Exception{

    public ItemNaoEmprestadoException() {
        super("Item não emprestado.");
    }
}

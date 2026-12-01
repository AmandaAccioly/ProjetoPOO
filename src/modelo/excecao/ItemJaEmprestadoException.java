package src.modelo.excecao;

public class ItemJaEmprestadoException extends Exception{

    public ItemJaEmprestadoException() {
        super("Este item já está emprestado.");
    }
    
}

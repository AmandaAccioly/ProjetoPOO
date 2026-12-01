package src.modelo.excecao;

public class FormatoArquivoInvalidoException extends Exception{
    public FormatoArquivoInvalidoException() {
        super("Formato do arquivo inválido.");
    }
}

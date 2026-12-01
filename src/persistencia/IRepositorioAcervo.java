package src.persistencia;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import src.modelo.entidade.Item;
import src.modelo.excecao.FormatoArquivoInvalidoException;

public interface IRepositorioAcervo {
    public List<Item> lerArquivo() throws FileNotFoundException, IOException, FormatoArquivoInvalidoException;
    public void gravarArquivo(Item item) throws IOException;
}
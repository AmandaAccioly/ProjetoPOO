package src.persistencia;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import src.modelo.entidade.Pessoa;
import src.modelo.excecao.FormatoArquivoInvalidoException;
import src.modelo.excecao.PessoaNaoEncontradaException;

public interface IRepositorioPessoas {
    public List<Pessoa> lerArquivo() throws FileNotFoundException, IOException, FormatoArquivoInvalidoException;
    public Pessoa procurarPessoa(String matricula) throws PessoaNaoEncontradaException, IOException, FileNotFoundException, FormatoArquivoInvalidoException;
}
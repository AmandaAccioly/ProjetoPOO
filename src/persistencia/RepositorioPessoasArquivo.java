package src.persistencia;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import src.modelo.entidade.Pessoa;
import src.modelo.excecao.FormatoArquivoInvalidoException;
import src.modelo.excecao.PessoaNaoEncontradaException;


public class RepositorioPessoasArquivo implements IRepositorioPessoas{
    private String caminhoArquivo;

    public RepositorioPessoasArquivo(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public List<Pessoa> lerArquivo() throws FileNotFoundException, IOException, FormatoArquivoInvalidoException{

        List<Pessoa> pessoas = new ArrayList<>();
        try (BufferedReader leitor = new BufferedReader(new InputStreamReader(new FileInputStream(caminhoArquivo), StandardCharsets.UTF_8))) {

        
            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                String linhaLimpa = linha.trim();

                if (linhaLimpa.isEmpty() || linhaLimpa.startsWith("#")) {
                    continue;
                }

                String[] partes = linhaLimpa.split(";");
                if (partes.length < 2) {
                    throw new FormatoArquivoInvalidoException();
                }

                String matricula = partes[0].trim();
                String nome = partes[1].trim();
                
                Pessoa pessoa = new Pessoa(matricula, nome);
                pessoas.add(pessoa);
                
            }  
            return Collections.unmodifiableList(pessoas);
        }
    }

    public Pessoa procurarPessoa(String matricula) throws PessoaNaoEncontradaException, IOException, FileNotFoundException, FormatoArquivoInvalidoException{
        Pessoa pessoaEncontrada = null;
        List<Pessoa> pessoas = this.lerArquivo();
        for(Pessoa pessoa: pessoas){
            if(pessoa.getMatricula().equals(matricula)){
                pessoaEncontrada = pessoa;
            }
        }
        if(pessoaEncontrada == null){
            throw new PessoaNaoEncontradaException();
        }
        return pessoaEncontrada;
    }
}

package src.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import src.modelo.entidade.Item;
import src.modelo.entidade.KitComponentes;
import src.modelo.entidade.Notebook;
import src.modelo.entidade.Projetor;
import src.modelo.excecao.FormatoArquivoInvalidoException;

public class RepositorioAcervoArquivo implements IRepositorioAcervo{

    private String caminhoArquivo;

    public RepositorioAcervoArquivo(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public Item criarItem(String tipo, String codigo, String descricao) throws FormatoArquivoInvalidoException{
        Item item = null;
        if(tipo.equals("Notebook")){
            item = new Notebook(codigo, descricao);
        }  
        else if(tipo.equals("Projetor")){
            item = new Projetor(codigo, descricao);
        }  
        else if(tipo.equals("Kit de componentes")){
            item = new KitComponentes(codigo, descricao);
        }
        else {
            throw new FormatoArquivoInvalidoException();
        }  
        return item;
    }

    public List<Item> lerArquivo() throws FileNotFoundException, IOException, FormatoArquivoInvalidoException{

        List<Item> itens = new ArrayList<>();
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
                if (partes.length < 3) {
                    throw new FormatoArquivoInvalidoException();
                }

                String tipo = partes[0].trim();
                String codigo = partes[1].trim();
                String descricao = partes[2].trim();
                
                Item item = criarItem(tipo, codigo, descricao);
                itens.add(item);
                
            }  
            return itens;
        }
    }

    public void gravarArquivo(Item item) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(caminhoArquivo, true), StandardCharsets.UTF_8))) {

            String linha = String.format("%s;%s;%s",item.getTipo(),item.getCodigo(),item.getDescricao()); 
                    
            escritor.write(linha);
            escritor.newLine();
            escritor.flush();
        }
    }

}
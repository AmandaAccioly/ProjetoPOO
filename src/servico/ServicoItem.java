package src.servico;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import src.modelo.entidade.Item;
import src.modelo.excecao.FormatoArquivoInvalidoException;
import src.modelo.excecao.ItemNaoEncontradoException;
import src.persistencia.IRepositorioAcervo;

public class ServicoItem {
    private IRepositorioAcervo repositorioAcervo;
    private List<Item> itens;

    public ServicoItem(IRepositorioAcervo repositorioAcervo) throws FileNotFoundException, IOException, FormatoArquivoInvalidoException {
        this.repositorioAcervo = repositorioAcervo;
        itens = repositorioAcervo.lerArquivo();
    }

    public Item procurarItem(String codigo) throws ItemNaoEncontradoException{
        Item itemEncontrado = null;
        for(Item item: itens){
            if(item.getCodigo().equals(codigo)){
                itemEncontrado = item;
            }
        }
        if(itemEncontrado == null){
            throw new ItemNaoEncontradoException();
        }
        return itemEncontrado;
    }

    public List<Item> listarItens(){
        return Collections.unmodifiableList(itens);
    }

    public List<Item> listarItensDisponiveis() {
        List<Item> disponiveis = new ArrayList<Item>();
        for (Item item: itens){
            if(!item.isEmprestado()){
                disponiveis.add(item);
            }
        }
        return Collections.unmodifiableList(disponiveis);
    }

    public List<Item> listarItensEmprestados() {
        List<Item> emprestados = new ArrayList<Item>();
        for (Item item: itens){
            if(item.isEmprestado()){
                emprestados.add(item);
            }
        }
        return Collections.unmodifiableList(emprestados);
    }

    public void adicionarItem(Item item) throws IOException{
        itens.add(item);
        repositorioAcervo.gravarArquivo(item);
    }
}

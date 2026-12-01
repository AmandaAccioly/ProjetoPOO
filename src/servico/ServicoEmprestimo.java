package src.servico;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import src.modelo.entidade.Emprestimo;
import src.modelo.entidade.Item;
import src.modelo.entidade.Pessoa;
import src.modelo.excecao.DataInvalidaException;
import src.modelo.excecao.EmprestimoNaoEncontradoException;
import src.modelo.excecao.FormatoArquivoInvalidoException;
import src.modelo.excecao.ItemJaEmprestadoException;
import src.modelo.excecao.ItemNaoEmprestadoException;
import src.modelo.excecao.ItemNaoEncontradoException;
import src.modelo.excecao.PessoaNaoEncontradaException;
import src.persistencia.IRepositorioPessoas;

public class ServicoEmprestimo {

    private ServicoItem servicoItem;
    private IRepositorioPessoas repositorioPessoas;
    private List<Emprestimo> emprestimos;

    public ServicoEmprestimo(ServicoItem servicoItem, IRepositorioPessoas repositorioPessoas) {
        this.servicoItem = servicoItem;
        this.repositorioPessoas = repositorioPessoas;
        emprestimos = new ArrayList<Emprestimo>();
    }
    
    public List<Emprestimo> getEmprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }

    public void registrarEmprestimo(String codigo, String matricula) throws ItemNaoEncontradoException, IOException, FileNotFoundException, ItemJaEmprestadoException, PessoaNaoEncontradaException, FormatoArquivoInvalidoException{
        Item item = servicoItem.procurarItem(codigo);
        if(item.isEmprestado()){
            throw new ItemJaEmprestadoException();
        }
        Pessoa pessoa = repositorioPessoas.procurarPessoa(matricula);

        Emprestimo emprestimo = new Emprestimo(item, pessoa);
        item.emprestar();
        emprestimos.add(emprestimo);
    }
    
    public BigDecimal registrarDevolucao(String codigo) throws EmprestimoNaoEncontradoException, ItemNaoEmprestadoException, DataInvalidaException{
        Emprestimo emprestimoEncontrado = null;
        
        for(Emprestimo emprestimo: emprestimos){
            Item item = emprestimo.getItem();
            String codigoDoItem = item.getCodigo();
            if(codigoDoItem.equals(codigo)){
                emprestimoEncontrado = emprestimo;
            }
        }
        if(emprestimoEncontrado == null){
            throw new EmprestimoNaoEncontradoException();
        }
        emprestimoEncontrado.setDataRealDevolucao(LocalDate.now());
        Item item = emprestimoEncontrado.getItem();
        item.devolver();
        
        emprestimos.remove(emprestimoEncontrado);
        if(emprestimoEncontrado.isAtrasado()){
            return emprestimoEncontrado.calcularMulta();
        }
        return BigDecimal.ZERO;
    }

    public BigDecimal calcularTotalMultas(){
        BigDecimal total = BigDecimal.ZERO;
        for (Emprestimo emprestimo : emprestimos){
            total = total.add(emprestimo.calcularMulta(emprestimo.diasAtraso()));
        }
        return total;
    }
}

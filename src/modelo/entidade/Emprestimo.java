package src.modelo.entidade;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import src.modelo.excecao.DataInvalidaException;

public class Emprestimo {
    private Item item;
    private Pessoa pessoa;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataRealDevolucao;


    public Emprestimo(Item item, Pessoa pessoa) {
        this(item, pessoa, LocalDate.now());
    }

    public Emprestimo(Item item, Pessoa pessoa, LocalDate dataEmprestimo) {
        this.item = item;
        this.pessoa = pessoa;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(item.getPrazoEmprestimoDias());
    }

    public Item getItem() {
        return item;
    }

    public void setDataRealDevolucao(LocalDate dataRealDevolucao) throws DataInvalidaException {
        if(dataRealDevolucao == null || dataRealDevolucao.isBefore(dataEmprestimo)){
            throw new DataInvalidaException();
        }
        this.dataRealDevolucao = dataRealDevolucao;
    }

    public boolean isAtrasado() {
        LocalDate agora = dataRealDevolucao;
        if(agora == null){
            agora = LocalDate.now();
        }
        return agora.compareTo(dataPrevistaDevolucao) > 0;
    }

    public int diasAtraso() {
        if (!isAtrasado()){
            return 0;
        }
        LocalDate agora = dataRealDevolucao;
        if(agora == null){
            agora = LocalDate.now();
        }
        return (int) ChronoUnit.DAYS.between(dataPrevistaDevolucao, agora);
    }

    public BigDecimal calcularMulta() {
        return item.calcularMulta(diasAtraso());
    }

    public BigDecimal calcularMulta(int diasDeAtraso) {
        return item.calcularMulta(diasDeAtraso);
    }

    @Override
    public String toString() {
        return "Item: " + item.getCodigo() + " | Pessoa: " + pessoa.getMatricula() + " | Data prevista de devolução: "
                + dataPrevistaDevolucao;
    }
}

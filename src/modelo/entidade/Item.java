package src.modelo.entidade;

import java.math.BigDecimal;
import src.modelo.excecao.ItemJaEmprestadoException;
import src.modelo.excecao.ItemNaoEmprestadoException;
import src.modelo.multa.RegraMulta;

public abstract class Item {
    private String tipo;
    private String codigo;
    private String descricao;
    private boolean emprestado;
    private RegraMulta regraMulta;

    public Item(String tipo, String codigo, String descricao, RegraMulta regraMulta) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("O código não pode ser nulo ou vazio.");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição não pode ser nula ou vazia.");
        }
        if (regraMulta == null) {
            throw new IllegalArgumentException("A regra de multa não pode ser nula.");
        }
        this.tipo = tipo;
        this.codigo = codigo;
        this.descricao = descricao;
        this.regraMulta = regraMulta;
        this.emprestado = false;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public abstract int getPrazoEmprestimoDias();

    public void emprestar() throws ItemJaEmprestadoException {
        if (!emprestado) {
            emprestado = true;
        } else {
            throw new ItemJaEmprestadoException();
        }
    }

    public void devolver() throws ItemNaoEmprestadoException {
        if (emprestado) {
            emprestado = false;
        } else {
            throw new ItemNaoEmprestadoException();
        }
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public BigDecimal calcularMulta(int diasAtraso) {
        return this.regraMulta.calcular(diasAtraso);
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo + " | Código: " + codigo + " | Descrição: " + descricao + " | Emprestado: " + emprestado;
    }
}
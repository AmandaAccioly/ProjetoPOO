package src.modelo.entidade;

import src.modelo.multa.MultaFixa;

public class Notebook extends Item{

    public Notebook(String codigo, String descricao) {
        super("Notebook", codigo, descricao, new MultaFixa());
    }

    @Override
    public int getPrazoEmprestimoDias() {
        return 7;
    }
    
}

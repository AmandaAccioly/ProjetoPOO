package src.modelo.entidade;

import src.modelo.multa.MultaProgressiva;

public class Projetor extends Item{

    public Projetor(String codigo, String descricao) {
        super("Projetor", codigo, descricao, new MultaProgressiva());
    }

    @Override
    public int getPrazoEmprestimoDias() {
        return 2;
    }
}

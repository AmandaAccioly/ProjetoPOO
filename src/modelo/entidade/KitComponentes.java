package src.modelo.entidade;

import src.modelo.multa.IsencaoMulta;

public class KitComponentes extends Item {

    public KitComponentes(String codigo, String descricao) {
        super("Kit de componentes", codigo, descricao, new IsencaoMulta());
    }

    @Override
    public int getPrazoEmprestimoDias() {
        return 15;
    }
}

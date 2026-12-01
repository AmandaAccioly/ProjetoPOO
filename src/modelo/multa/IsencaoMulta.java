package src.modelo.multa;

import java.math.BigDecimal;

public class IsencaoMulta implements RegraMulta{

    @Override 
    public BigDecimal calcular(int diasAtraso) {
        return BigDecimal.ZERO;
    }
    
}

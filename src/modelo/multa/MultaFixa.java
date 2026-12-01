package src.modelo.multa;

import java.math.BigDecimal;

public class MultaFixa implements RegraMulta {

    @Override 
    public BigDecimal calcular(int diasAtraso) {
        if (diasAtraso <= 0) {
            return BigDecimal.ZERO;
        }
        return BigDecimal.valueOf(diasAtraso).multiply(BigDecimal.valueOf(5.00));
    }
}

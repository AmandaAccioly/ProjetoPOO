package src.modelo.multa;

import java.math.BigDecimal;

public class MultaProgressiva implements RegraMulta{

    @Override 
    public BigDecimal calcular(int diasAtraso) {
        if(diasAtraso <= 0){
            return BigDecimal.ZERO; 
        }
        return BigDecimal.valueOf(10.00).add(BigDecimal.valueOf(diasAtraso - 1).multiply(BigDecimal.valueOf(5.00)));
    }
    
}

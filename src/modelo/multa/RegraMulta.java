package src.modelo.multa;
import java.math.BigDecimal;


public interface RegraMulta {
    BigDecimal calcular(int diasAtraso);
}
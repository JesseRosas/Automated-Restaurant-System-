import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal discount(BigDecimal subtotal);
}

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum PricingPlan implements PricingStrategy {
    STANDARD("Standard pricing", "0.00") {
        @Override
        public BigDecimal discount(BigDecimal subtotal) {
            return BigDecimal.ZERO;
        }
    },
    STUDENT("Student discount (10%)", "0.10"),
    STAFF("Staff discount (15%)", "0.15");

    private final String label;
    private final BigDecimal rate;

    PricingPlan(String label, String rate) {
        this.label = label;
        this.rate = new BigDecimal(rate);
    }

    @Override
    public BigDecimal discount(BigDecimal subtotal) {
        return subtotal.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return label;
    }
}

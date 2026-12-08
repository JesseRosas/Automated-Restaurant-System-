import java.math.BigDecimal;

public final class MenuItem {
    private final int number;
    private final String description;
    private final BigDecimal cost;

    public MenuItem(int number, String description, String cost) {
        this.number = number;
        this.description = description;
        this.cost = new BigDecimal(cost);
    }

    public int getNumber() { return number; }
    public String getDescription() { return description; }
    public BigDecimal getCost() { return cost; }
}

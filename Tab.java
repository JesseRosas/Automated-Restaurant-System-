import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class Tab {
    private final Menu menu;
    private final Orders orders;

    public Tab(Menu menu, Orders orders) {
        this.menu = menu;
        this.orders = orders;
    }

    public String[] toLines() {
        Map<Integer, Integer> quantities = new LinkedHashMap<>();
        for (OrderItem item : orders.getItems()) {
            quantities.merge(item.getItemNumber(), 1, Integer::sum);
        }

        List<String> lines = new ArrayList<>();
        BigDecimal subtotal = new BigDecimal("0.00");
        for (Map.Entry<Integer, Integer> entry : quantities.entrySet()) {
            MenuItem item = menu.getItem(entry.getKey());
            int quantity = entry.getValue();
            BigDecimal lineTotal = item.getCost().multiply(BigDecimal.valueOf(quantity));
            subtotal = subtotal.add(lineTotal);
            lines.add(String.format("%2d x %-20s %9s",
                quantity, item.getDescription(), currency(lineTotal)));
        }
        if (lines.isEmpty()) {
            lines.add("No items ordered.");
        }
        BigDecimal discount = orders.getPricing().discount(subtotal);
        lines.add("");
        lines.add(String.format("%-25s %9s", "Subtotal", currency(subtotal)));
        if (discount.signum() > 0) {
            lines.add(String.format("%-25s %9s", "Discount", "-" + currency(discount)));
        }
        lines.add(String.format("%-25s %9s", "Total", currency(subtotal.subtract(discount))));
        return lines.toArray(new String[0]);
    }

    public static String currency(BigDecimal amount) {
        return NumberFormat.getCurrencyInstance(Locale.US).format(amount);
    }
}

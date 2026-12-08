import java.util.List;

public final class Aggregator {
    public static final int TABLE_COUNT = 4;

    private final Menu menu = new Menu();
    private final List<Orders> tables = List.of(
        new Orders(), new Orders(), new Orders(), new Orders()
    );

    public Menu getMenu() {
        return menu;
    }

    public Orders getOrders(int table) {
        if (table < 1 || table > TABLE_COUNT) {
            throw new IllegalArgumentException("Unknown table " + table);
        }
        return tables.get(table - 1);
    }
}

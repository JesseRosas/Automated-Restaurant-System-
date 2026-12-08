import java.util.List;

public final class Menu {
    private final List<MenuItem> items = List.of(
        new MenuItem(1, "Roast Beef", "18.50"),
        new MenuItem(2, "Chicken Korma", "16.75"),
        new MenuItem(3, "Jiaozi", "14.25"),
        new MenuItem(4, "Blackened Salmon", "21.00"),
        new MenuItem(5, "Mushroom Risotto", "16.00"),
        new MenuItem(6, "BBQ Jackfruit Bowl", "15.50")
    );

    public List<MenuItem> getItems() {
        return items;
    }

    public MenuItem getItem(int number) {
        return items.stream()
            .filter(item -> item.getNumber() == number)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unknown menu item " + number));
    }
}

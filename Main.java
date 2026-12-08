import javax.swing.SwingUtilities;

public final class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SystemInterface restaurant = new SystemInterface(new Aggregator());
            new RestaurantFrame(restaurant).setVisible(true);
        });
    }
}

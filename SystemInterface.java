import java.beans.PropertyChangeListener;
import java.util.List;

public final class SystemInterface {
    private final Aggregator aggregator;
    private final Invoker invoker;

    public SystemInterface(Aggregator aggregator) {
        this.aggregator = aggregator;
        invoker = new Invoker(aggregator);
    }

    public List<MenuItem> displayMenu() {
        return invoker.displayMenu();
    }

    public MenuItem submitOrder(int table, int itemNumber) {
        return invoker.submitOrder(table, itemNumber);
    }

    public String[] displayTab(int table) {
        return invoker.displayTab(table);
    }

    public void setPricing(int table, PricingPlan pricing) {
        invoker.setPricing(table, pricing);
    }

    public PricingStrategy getPricing(int table) {
        return aggregator.getOrders(table).getPricing();
    }

    public int getItemCount(int table) {
        return aggregator.getOrders(table).getItems().size();
    }

    public String[] payTab(int table) {
        return invoker.payTab(table);
    }

    public void addOrderListener(int table, PropertyChangeListener listener) {
        aggregator.getOrders(table).addListener(listener);
    }
}

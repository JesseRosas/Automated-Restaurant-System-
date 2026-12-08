import java.util.List;

public final class Invoker {
    private final Aggregator aggregator;

    public Invoker(Aggregator aggregator) {
        this.aggregator = aggregator;
    }

    public List<MenuItem> displayMenu() {
        return new DisplayMenuCommand(aggregator).execute();
    }

    public MenuItem submitOrder(int table, int itemNumber) {
        return new SubmitOrderCommand(aggregator, table, itemNumber).execute();
    }

    public String[] displayTab(int table) {
        return new DisplayTabCommand(aggregator, table).execute();
    }

    public Void setPricing(int table, PricingStrategy pricing) {
        return new SetPricingCommand(aggregator, table, pricing).execute();
    }

    public String[] payTab(int table) {
        return new PayTabCommand(aggregator, table).execute();
    }
}

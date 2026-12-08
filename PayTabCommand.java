public final class PayTabCommand implements Command<String[]> {
    private final Aggregator aggregator;
    private final int table;

    public PayTabCommand(Aggregator aggregator, int table) {
        this.aggregator = aggregator;
        this.table = table;
    }

    @Override
    public String[] execute() {
        Orders orders = aggregator.getOrders(table);
        if (orders.getItems().isEmpty()) {
            throw new IllegalStateException("Add an order before closing the tab.");
        }
        String[] receipt = new Tab(aggregator.getMenu(), orders).toLines();
        orders.clear();
        return receipt;
    }
}

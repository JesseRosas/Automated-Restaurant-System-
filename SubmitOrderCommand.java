public final class SubmitOrderCommand implements Command<MenuItem> {
    private final Aggregator aggregator;
    private final int table;
    private final int itemNumber;

    public SubmitOrderCommand(Aggregator aggregator, int table, int itemNumber) {
        this.aggregator = aggregator;
        this.table = table;
        this.itemNumber = itemNumber;
    }

    @Override
    public MenuItem execute() {
        MenuItem item = aggregator.getMenu().getItem(itemNumber);
        aggregator.getOrders(table).add(new OrderItem(itemNumber));
        return item;
    }
}

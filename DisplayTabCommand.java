public final class DisplayTabCommand implements Command<String[]> {
    private final Aggregator aggregator;
    private final int table;

    public DisplayTabCommand(Aggregator aggregator, int table) {
        this.aggregator = aggregator;
        this.table = table;
    }

    @Override
    public String[] execute() {
        return new Tab(aggregator.getMenu(), aggregator.getOrders(table)).toLines();
    }
}

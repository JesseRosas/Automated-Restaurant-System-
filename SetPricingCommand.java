public final class SetPricingCommand implements Command<Void> {
    private final Aggregator aggregator;
    private final int table;
    private final PricingStrategy pricing;

    public SetPricingCommand(Aggregator aggregator, int table, PricingStrategy pricing) {
        this.aggregator = aggregator;
        this.table = table;
        this.pricing = pricing;
    }

    @Override
    public Void execute() {
        aggregator.getOrders(table).setPricing(pricing);
        return null;
    }
}

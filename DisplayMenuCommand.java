import java.util.List;

public final class DisplayMenuCommand implements Command<List<MenuItem>> {
    private final Aggregator aggregator;

    public DisplayMenuCommand(Aggregator aggregator) {
        this.aggregator = aggregator;
    }

    @Override
    public List<MenuItem> execute() {
        return aggregator.getMenu().getItems();
    }
}

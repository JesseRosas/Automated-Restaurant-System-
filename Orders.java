import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

public final class Orders {
    private final List<OrderItem> items = new ArrayList<>();
    private final PropertyChangeSupport changes = new PropertyChangeSupport(this);
    private PricingStrategy pricing = PricingPlan.STANDARD;

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public PricingStrategy getPricing() {
        return pricing;
    }

    public void add(OrderItem item) {
        int previousCount = items.size();
        items.add(item);
        changes.firePropertyChange("itemCount", previousCount, items.size());
    }

    public void setPricing(PricingStrategy pricing) {
        PricingStrategy previous = this.pricing;
        this.pricing = pricing;
        changes.firePropertyChange("pricing", previous, pricing);
    }

    public void clear() {
        int previousCount = items.size();
        PricingStrategy previousPricing = pricing;
        items.clear();
        pricing = PricingPlan.STANDARD;
        changes.firePropertyChange("itemCount", previousCount, 0);
        changes.firePropertyChange("pricing", previousPricing, pricing);
    }

    public void addListener(PropertyChangeListener listener) {
        changes.addPropertyChangeListener(listener);
    }
}

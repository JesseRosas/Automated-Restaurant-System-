import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public final class RestaurantFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final Color BLACK = new Color(0x151515);
    private static final Color GOLD = new Color(0xFFBB00);
    private static final Color PAPER = new Color(0xF5F2E8);

    private final transient SystemInterface restaurant;
    private final JComboBox<Integer> tablePicker = new JComboBox<>();
    private final JComboBox<PricingPlan> pricingPicker = new JComboBox<>(PricingPlan.values());
    private final JTextArea receipt = new JTextArea(12, 36);
    private final JButton payButton = button("Close tab", true);
    private final JLabel status = new JLabel("Select an entrée to start an order.");
    private boolean refreshingPricing;

    public RestaurantFrame(SystemInterface restaurant) {
        super("Tiger Table");
        this.restaurant = restaurant;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(BLACK);
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        JLabel title = heading("Tiger Table", 28);
        title.setForeground(GOLD);
        header.add(title, BorderLayout.WEST);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 2));
        controls.setOpaque(false);
        JLabel tableLabel = new JLabel("Table");
        tableLabel.setForeground(Color.WHITE);
        tableLabel.setLabelFor(tablePicker);
        controls.add(tableLabel);
        controls.add(tablePicker);
        header.add(controls, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(1, 2, 20, 0));
        content.setBackground(PAPER);
        content.setBorder(BorderFactory.createEmptyBorder(22, 24, 14, 24));
        content.add(createMenu());
        content.add(createTab());
        add(content, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(PAPER);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 24, 18, 24));
        footer.add(status);
        add(footer, BorderLayout.SOUTH);

        for (int table = 1; table <= Aggregator.TABLE_COUNT; table++) {
            tablePicker.addItem(table);
            int observedTable = table;
            restaurant.addOrderListener(table, event -> {
                if (observedTable == selectedTable()) {
                    refreshTab();
                }
            });
        }

        tablePicker.addActionListener(event -> {
            refreshTab();
            status.setText("Viewing table " + selectedTable() + ".");
        });
        pricingPicker.addActionListener(event -> {
            if (!refreshingPricing) {
                restaurant.setPricing(selectedTable(), (PricingPlan) pricingPicker.getSelectedItem());
                status.setText("Pricing updated for table " + selectedTable() + ".");
            }
        });
        payButton.addActionListener(event -> closeTab());
        refreshTab();
        pack();
        setMinimumSize(new Dimension(860, 510));
        setSize(Math.max(900, getWidth()), Math.max(520, getHeight()));
        setLocationRelativeTo(null);
    }

    private JPanel createMenu() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.add(heading("Entrée menu", 22), BorderLayout.NORTH);
        JPanel cards = new JPanel(new GridLayout(0, 2, 10, 10));
        cards.setOpaque(false);

        for (MenuItem item : restaurant.displayMenu()) {
            JPanel card = new JPanel(new BorderLayout(0, 6));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, GOLD),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
            ));
            card.add(heading(item.getDescription(), 15), BorderLayout.NORTH);
            card.add(new JLabel(Tab.currency(item.getCost())), BorderLayout.CENTER);
            JButton add = button("Add to order", false);
            add.getAccessibleContext().setAccessibleName("Add " + item.getDescription());
            add.addActionListener(event -> {
                MenuItem submitted = restaurant.submitOrder(selectedTable(), item.getNumber());
                status.setText(submitted.getDescription() + " added to table " + selectedTable() + ".");
            });
            card.add(add, BorderLayout.SOUTH);
            cards.add(card);
        }
        panel.add(cards, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.add(heading("Current tab", 22), BorderLayout.NORTH);

        receipt.setEditable(false);
        receipt.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        receipt.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        receipt.getAccessibleContext().setAccessibleName("Current tab");
        panel.add(new JScrollPane(receipt), BorderLayout.CENTER);

        JPanel actions = new JPanel(new BorderLayout(10, 0));
        actions.setOpaque(false);
        JLabel label = new JLabel("Pricing");
        label.setLabelFor(pricingPicker);
        actions.add(label, BorderLayout.WEST);
        actions.add(pricingPicker, BorderLayout.CENTER);
        actions.add(payButton, BorderLayout.EAST);
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshTab() {
        int table = selectedTable();
        receipt.setText(String.join("\n", restaurant.displayTab(table)));
        receipt.setCaretPosition(0);
        payButton.setEnabled(restaurant.getItemCount(table) > 0);
        refreshingPricing = true;
        pricingPicker.setSelectedItem(restaurant.getPricing(table));
        refreshingPricing = false;
    }

    private int selectedTable() {
        return (Integer) tablePicker.getSelectedItem();
    }

    private void closeTab() {
        int table = selectedTable();
        int choice = JOptionPane.showConfirmDialog(this,
            "Record payment and close the tab for table " + table + "?",
            "Close tab", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            String[] paidTab = restaurant.payTab(table);
            status.setText("Payment recorded for table " + table + ".");
            JTextArea paidReceipt = new JTextArea(String.join("\n", paidTab));
            paidReceipt.setEditable(false);
            paidReceipt.setFont(receipt.getFont());
            JScrollPane paidScroll = new JScrollPane(paidReceipt);
            paidScroll.setPreferredSize(new Dimension(350, 200));
            JOptionPane.showMessageDialog(this, paidScroll,
                "Paid tab for table " + table, JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private static JLabel heading(String text, int size) {
        JLabel label = new JLabel(text);
        label.setForeground(BLACK);
        label.setFont(label.getFont().deriveFont(Font.BOLD, (float) size));
        return label;
    }

    private static JButton button(String text, boolean primary) {
        JButton button = new JButton(text);
        button.setBackground(primary ? GOLD : BLACK);
        button.setForeground(primary ? BLACK : Color.WHITE);
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setOpaque(true);
        button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        return button;
    }
}

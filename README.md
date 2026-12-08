Jesse Rosas and Chase Rebstock

# Tiger Table

Tiger Table is a Java Swing restaurant ordering app built for COSC 436. Its Towson inspired black and gold interface lets staff browse an entree menu, add orders for four tables, and see each table’s itemized tab. Staff can apply a student or staff discount and close the tab to view a receipt. Orders are held in memory, and payment is simulated.

## Design patterns

- **Command** packages actions such as displaying the menu, submitting an order, and displaying a tab.
- **Strategy** lets each table use standard pricing or a percentage discount.
- **Observer** refreshes the displayed tab when that table’s orders or pricing change.

## Run the app

Use JDK 11 or later. From the project folder, run:

```sh
javac *.java
java Main
```

You can also run `Main.java` from your IDE.

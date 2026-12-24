

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Printable> items = new ArrayList<>();
        items.add(new Book("Java Programming", 45.00, "John Smith"));
        items.add(new Invoice("INV-1001", 75.0));
        items.add(new Book("OOP Explained", 30.00, "Jane Murphy"));
        items.add(new Customer("Alex Murphy", "alex@example.com"));

        Displayservice service = new Displayservice();
        service.displayAll(items);

        Identifiable identifiableInvoice = new Invoice("INV-1002", 12.5);
        System.out.println("Invoice ID: " + identifiableInvoice.getId());
    }
}

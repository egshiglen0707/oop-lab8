import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Storekeeper storekeeper = new Storekeeper("EMP-001", "Storekeeper One");
        Warehouse warehouse = new Warehouse("WH-001", "Central Warehouse", storekeeper);
        storekeeper.setWarehouse(warehouse);

        Product product = new Product("P-001", "Notebook", "piece");
        IncomingInvoice incomingInvoice = new IncomingInvoice(
                "IN-001",
                warehouse,
                LocalDate.now(),
                "Supplier A");

        incomingInvoice.addLine(product, 20);

        System.out.println("Warehouse class design demo created.");
    }
}

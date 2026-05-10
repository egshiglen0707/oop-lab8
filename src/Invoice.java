import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Invoice {
    private String invoiceNumber;
    private Warehouse warehouse;
    private LocalDate date;
    private List<InvoiceLine> lines;

    public Invoice(String invoiceNumber, Warehouse warehouse, LocalDate date) {
        this.invoiceNumber = invoiceNumber;
        this.warehouse = warehouse;
        this.date = date;
        this.lines = new ArrayList<>();
    }

    public void addLine(Product product, int quantity) {
    }

    public abstract void printInvoice();

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<InvoiceLine> getLines() {
        return lines;
    }
}

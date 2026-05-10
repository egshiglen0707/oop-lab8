import java.time.LocalDate;

public class IncomingInvoice extends Invoice {
    private String deliveredBy;

    public IncomingInvoice(String invoiceNumber, Warehouse warehouse, LocalDate date, String deliveredBy) {
        super(invoiceNumber, warehouse, date);
        this.deliveredBy = deliveredBy;
    }

    @Override
    public void printInvoice() {
    }

    public String getDeliveredBy() {
        return deliveredBy;
    }
}

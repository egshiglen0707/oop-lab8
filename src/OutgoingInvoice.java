import java.time.LocalDate;

public class OutgoingInvoice extends Invoice {
    private String receivedBy;

    public OutgoingInvoice(String invoiceNumber, Warehouse warehouse, LocalDate date, String receivedBy) {
        super(invoiceNumber, warehouse, date);
        this.receivedBy = receivedBy;
    }

    @Override
    public void printInvoice() {
    }

    public String getReceivedBy() {
        return receivedBy;
    }
}

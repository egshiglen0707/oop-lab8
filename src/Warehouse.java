import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private String code;
    private String name;
    private Storekeeper storekeeper;
    private List<StockItem> stockItems;
    private List<Invoice> invoices;

    public Warehouse(String code, String name, Storekeeper storekeeper) {
        this.code = code;
        this.name = name;
        this.storekeeper = storekeeper;
        this.stockItems = new ArrayList<>();
        this.invoices = new ArrayList<>();
    }

    public void receiveProducts(IncomingInvoice invoice) {
    }

    public void issueProducts(OutgoingInvoice invoice) {
    }

    public StockReport createStockReport() {
        return null;
    }

    public StorekeeperReport createStorekeeperReport(ReportPeriod period) {
        return null;
    }

    public StockItem findStockItem(Product product) {
        return null;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Storekeeper getStorekeeper() {
        return storekeeper;
    }

    public List<StockItem> getStockItems() {
        return stockItems;
    }

    public List<Invoice> getInvoices() {
        return invoices;
    }
}

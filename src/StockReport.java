import java.util.ArrayList;
import java.util.List;

public class StockReport {
    private Warehouse warehouse;
    private List<StockItem> stockItems;

    public StockReport(Warehouse warehouse) {
        this.warehouse = warehouse;
        this.stockItems = new ArrayList<>();
    }

    public void filterByProduct(Product product) {
    }

    public void printReport() {
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public List<StockItem> getStockItems() {
        return stockItems;
    }
}

import java.time.LocalDate;

public class InventoryCount {
    private Warehouse warehouse;
    private Product product;
    private LocalDate countDate;
    private int expectedQuantity;
    private int realQuantity;

    public InventoryCount(
            Warehouse warehouse,
            Product product,
            LocalDate countDate,
            int expectedQuantity,
            int realQuantity) {
        this.warehouse = warehouse;
        this.product = product;
        this.countDate = countDate;
        this.expectedQuantity = expectedQuantity;
        this.realQuantity = realQuantity;
    }

    public int calculateDifference() {
        return realQuantity - expectedQuantity;
    }

    public void applyAdjustment() {
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public Product getProduct() {
        return product;
    }

    public LocalDate getCountDate() {
        return countDate;
    }

    public int getExpectedQuantity() {
        return expectedQuantity;
    }

    public int getRealQuantity() {
        return realQuantity;
    }
}

public class Storekeeper {
    private String employeeId;
    private String fullName;
    private Warehouse warehouse;

    public Storekeeper(String employeeId, String fullName) {
        this.employeeId = employeeId;
        this.fullName = fullName;
    }

    public IncomingInvoice createIncomingInvoice() {
        return null;
    }

    public OutgoingInvoice createOutgoingInvoice() {
        return null;
    }

    public StockReport viewStockReport() {
        return null;
    }

    public StorekeeperReport viewStorekeeperReport(ReportPeriod period) {
        return null;
    }

    public InventoryCount performInventoryCount(Product product, int realQuantity) {
        return null;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }
}

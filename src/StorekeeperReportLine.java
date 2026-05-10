public class StorekeeperReportLine {
    private Product product;
    private int openingBalance;
    private int totalIncoming;
    private int totalOutgoing;
    private int closingBalance;

    public StorekeeperReportLine(
            Product product,
            int openingBalance,
            int totalIncoming,
            int totalOutgoing,
            int closingBalance) {
        this.product = product;
        this.openingBalance = openingBalance;
        this.totalIncoming = totalIncoming;
        this.totalOutgoing = totalOutgoing;
        this.closingBalance = closingBalance;
    }

    public Product getProduct() {
        return product;
    }

    public int getOpeningBalance() {
        return openingBalance;
    }

    public int getTotalIncoming() {
        return totalIncoming;
    }

    public int getTotalOutgoing() {
        return totalOutgoing;
    }

    public int getClosingBalance() {
        return closingBalance;
    }
}

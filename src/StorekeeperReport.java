import java.util.ArrayList;
import java.util.List;

public class StorekeeperReport {
    private Storekeeper storekeeper;
    private ReportPeriod period;
    private List<StorekeeperReportLine> lines;

    public StorekeeperReport(Storekeeper storekeeper, ReportPeriod period) {
        this.storekeeper = storekeeper;
        this.period = period;
        this.lines = new ArrayList<>();
    }

    public void filterByProduct(Product product) {
    }

    public void printReport() {
    }

    public Storekeeper getStorekeeper() {
        return storekeeper;
    }

    public ReportPeriod getPeriod() {
        return period;
    }

    public List<StorekeeperReportLine> getLines() {
        return lines;
    }
}

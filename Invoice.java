
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Invoice {

    private Bill bill;
    private LocalDateTime invoiceDate;

    // Invoice ID database nunchi generate ayye numeric value kabatti int use chesthunnam.
    private int invoiceId;

    // Invoice create chesinappudu database generated ID and Bill object receive chestham.
    public Invoice(int invoiceId, Bill bill) {

        this.invoiceId = invoiceId;
        this.bill = bill;
        this.invoiceDate = LocalDateTime.now();
    }

    // Database generated invoice ID return chesthundi.
    public int getInvoiceId() {
        return invoiceId;
    }

    public Bill getBill() {
        return bill;
    }

    public LocalDateTime getInvoiceDate() {
        return invoiceDate;
    }

    // Invoice date ni readable format lo display cheyyadaniki.
    public String getFormattedDate() {

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return invoiceDate.format(formatter);
    }
}


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Invoice {

    private String invoiceId;
    private Bill bill;
    private LocalDateTime invoiceDate;

    // Constructor
    public Invoice(String invoiceId, Bill bill) {

        // Invoice ki unique ID assign chesthunnam.
        this.invoiceId = invoiceId;

        // Ee invoice ye bill nunchi generate ayyindo store chesthunnam.
        this.bill = bill;

        // Invoice create ayina current date and time store chesthunnam.
        this.invoiceDate = LocalDateTime.now();
    }

    public String getInvoiceId() {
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

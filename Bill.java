
import java.util.ArrayList;

public class Bill {

    private String billId;
    private Customer customer;
    private ArrayList<BillItem> items;

    // Bill create chesinappudu bill details initialize chestham.
    public Bill(String billId, Customer customer) {

        this.billId = billId;
        this.customer = customer;

        // Ee bill lo products store cheyyadaniki empty list.
        this.items = new ArrayList<>();
    }

    public String getBillId() {
        return billId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<BillItem> getItems() {
        return items;
    }

    // Bill ki product item add chesthunnam.
    public void addItem(BillItem item) {
        items.add(item);
    }
}

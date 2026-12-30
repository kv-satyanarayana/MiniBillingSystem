import java.util.ArrayList;

public class Bill {

    // MySQL generate chesina numeric bill ID store chestham.
    private int billId;
    private Customer customer;
    private ArrayList<BillItem> items;

    // Database nunchi vachina bill ID and customer details initialize chestham.
    public Bill(int billId, Customer customer) {

        this.billId = billId;
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    // Bill ID return chesthundi.
    public int getBillId() {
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
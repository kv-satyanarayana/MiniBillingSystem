//Ee imports JDBC dwara MySQL database tho connect avvadaniki, SQL queries execute cheyyadaniki, results retrieve cheyyadaniki use avuthayi.

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BillingService {

    // Customers, products, bills and invoices store cheyyadaniki ArrayLists.
    private ArrayList<Customer> customers;
    private ArrayList<Product> products;
    private ArrayList<Bill> bills;
    private ArrayList<Invoice> invoices;

    // Bill and Invoice IDs automatic ga generate cheyyadaniki counters.
    private int nextBillNumber;
    private int nextInvoiceNumber;


    // CONSTRUCTOR
    public BillingService() {

        // BillingService object create ayinappudu empty lists initialize avuthayi.
        this.customers = new ArrayList<>();
        this.products = new ArrayList<>();
        this.bills = new ArrayList<>();
        this.invoices = new ArrayList<>();

        // First Bill ID BILL-001 and Invoice ID INV-001 nunchi start avuthayi.
        this.nextBillNumber = 1;
        this.nextInvoiceNumber = 1;
    }


    // ADD CUSTOMER
    public void addCustomer(Customer customer) {

        // Same email tho duplicate customer create kakunda check chesthunnam.
        if (findCustomerByEmail(customer.getEmail()) != null) {
            System.out.println("Customer with this email already exists!");
            return;
        }

        customers.add(customer);

        System.out.println("Customer added successfully!");
    }


    // ADD PRODUCT
    public void addProduct(Product product) {

        products.add(product);

        System.out.println("Product added successfully!");
    }


    // DISPLAY CUSTOMERS
    public void displayCustomers() {

        System.out.println("\n===== CUSTOMER LIST =====");

        for (Customer customer : customers) {

            System.out.println(
                customer.getCustomerName() + " - " +
                customer.getEmail() + " - " +
                customer.getPhoneNumber()
            );
        }
    }


    // DISPLAY PRODUCTS
    public void displayProducts() {

        System.out.println("\n===== PRODUCT LIST =====");

        for (Product product : products) {

            System.out.println(
                product.getProductId() + " - " +
                product.getProductName() + " - Rs." +
                product.getPrice()
            );
        }
    }


    // FIND CUSTOMER USING EMAIL
    public Customer findCustomerByEmail(String email) {

        for (Customer customer : customers) {

            // Customer email input email tho match chesthunnam.
            if (customer.getEmail().equalsIgnoreCase(email)) {

                return customer;
            }
        }

        // Customer dorakakapothe null return chesthunnam.
        return null;
    }


    // FIND PRODUCT USING ID
    public Product findProduct(int id) {

        for (Product product : products) {

            if (product.getProductId() == id) {

                return product;
            }
        }

        return null;
    }


    // CREATE NEW BILL
    public Bill createBill(Customer customer) {

        // Automatic ga unique Bill ID generate chesthunnam.
        String billId = String.format("BILL-%03d", nextBillNumber);

        nextBillNumber++;

        // Customer ki sambandhinchina new Bill object create chesthunnam.
        Bill bill = new Bill(billId, customer);

        // Create chesina bill ni main bills list lo store chesthunnam.
        bills.add(bill);

        return bill;
    }


    // RETRIEVE CUSTOMER BILLS USING EMAIL
    public ArrayList<Bill> getCustomerBills(String email) {

        // Particular customer bills store cheyyadaniki empty list.
        ArrayList<Bill> customerBills = new ArrayList<>();

        for (Bill bill : bills) {

            // Bill lo unna customer email input email tho match chesthunnam.
            if (bill.getCustomer().getEmail().equalsIgnoreCase(email)) {

                customerBills.add(bill);
            }
        }

        return customerBills;
    }


    // FIND BILL USING BILL ID
    public Bill findBill(String billId) {

        for (Bill bill : bills) {

            if (bill.getBillId().equalsIgnoreCase(billId)) {

                return bill;
            }
        }

        return null;
    }


    // GENERATE INVOICE
    public Invoice generateInvoice(Bill bill) {

        // Ee bill ki already invoice generate ayyinda check chesthunnam.
        for (Invoice invoice : invoices) {

            if (invoice.getBill().getBillId().equals(bill.getBillId())) {

                System.out.println("Invoice already generated for this bill!");

                return invoice;
            }
        }

        // Automatic ga unique Invoice ID generate chesthunnam.
        String invoiceId = String.format("INV-%03d", nextInvoiceNumber);

        nextInvoiceNumber++;

        // Selected bill nunchi new Invoice object create chesthunnam.
        Invoice invoice = new Invoice(invoiceId, bill);

        // Generated invoice ni invoices list lo store chesthunnam.
        invoices.add(invoice);

        return invoice;
    }


    // CALCULATE TOTAL BILL
    public double calculateTotal(ArrayList<BillItem> items) {

        double total = 0;

        // Bill lo unna prathi item subtotal ni total ki add chesthunnam.
        for (BillItem item : items) {

            total += item.getSubtotal();
        }

        return total;
    }
}

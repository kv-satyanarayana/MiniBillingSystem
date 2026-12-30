
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // BillingService object create chesthunnam.
    // Ee object customers, products, bills and invoices manage chesthundi.
    static BillingService billingService = new BillingService();


    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== MINI BILLING SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Product");
            System.out.println("3. View Customers");
            System.out.println("4. View Products");
            System.out.println("5. Create New Bill");
            System.out.println("6. View Customer Bills");
            System.out.println("7. Generate Invoice");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    addProduct();
                    break;

                case 3:
                    billingService.displayCustomers();
                    break;

                case 4:
                    billingService.displayProducts();
                    break;

                case 5:
                    createNewBillMenu();
                    break;

                case 6:
                    viewCustomerBills();
                    break;

                case 7:
                    generateInvoiceMenu();
                    break;

                case 8:
                    System.out.println("Thank you for using Mini Billing System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }


    // ADD CUSTOMER
    public static void addCustomer() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        // Customer object create chesthunnam.
        Customer customer = new Customer(name, email, phone);

        // Customer ni BillingService ki pass chesthunnam.
        billingService.addCustomer(customer);
    }


    // ADD PRODUCT
    public static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        // Product object create chesthunnam.
        Product product = new Product(id, name, price);

        billingService.addProduct(product);
    }


    // CREATE NEW BILL MENU
    public static void createNewBillMenu() {

        // Bill create cheyyadaniki mundhu customer email aduguthunnam.
        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();

        // Email use chesi customer ni search chesthunnam.
        Customer customer = billingService.findCustomerByEmail(email);

        if (customer == null) {

            System.out.println("Customer not found!");
            return;
        }

        System.out.println("\nCustomer Found!");
        System.out.println("Name: " + customer.getCustomerName());

        createNewBill(customer);
    }


    
    public static void createNewBill(Customer customer) {

        // Mundhu products ni temporary list lo store chesthunnam.
        // Inka actual Bill object create cheyyaledu.
        ArrayList<BillItem> items = new ArrayList<>();

        int choice;

        do {

            billingService.displayProducts();

            System.out.print("\nEnter Product ID: ");
            int productId = sc.nextInt();

            Product product = billingService.findProduct(productId);

            if (product == null) {

                System.out.println("Product not found!");

            } else {

                System.out.print("Enter Quantity: ");
                int quantity = sc.nextInt();

                if (quantity <= 0) {

                    System.out.println("Quantity must be greater than zero!");

                } else {

                    // Product and quantity tho BillItem object create chesthunnam.
                    BillItem item = new BillItem(product, quantity);

                    // Temporary list lo item add chesthunnam.
                    items.add(item);

                    System.out.println("Product added successfully!");
                }
            }

            System.out.print("\nAdd another product? (1 = Yes, 0 = No): ");
            choice = sc.nextInt();

        } while (choice == 1);

        sc.nextLine();

        // Customer em products add cheyyakapothe bill create cheyyamu.
        if (items.isEmpty()) {

            System.out.println("\nNo products added. Bill was not created!");
            return;
        }

        // At least one product add ayyaka actual Bill object create chesthunnam.
        Bill bill = billingService.createBill(customer);

        // Temporary items ante eppudu dhaka arraylist lo store chesina products ni actual Bill object ki add chesthunnam.
        for (BillItem item : items) {

            billingService.addItemToBill(
                bill,
                item.getProduct(),
                item.getQuantity()
            );
        }

        System.out.println("\nBill Created Successfully!");
        System.out.println("Bill ID: " + bill.getBillId());

        displayBill(bill);
    }


    // VIEW CUSTOMER BILLS
    public static void viewCustomerBills() {

        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();

        Customer customer = billingService.findCustomerByEmail(email);

        if (customer == null) {

            System.out.println("Customer not found!");
            return;
        }

        // Customer email use chesi bills retrieve chesthunnam.
        ArrayList<Bill> customerBills =billingService.getCustomerBills(email);

        if (customerBills.isEmpty()) {

            System.out.println("No bills found for this customer.");
            return;
        }

        System.out.println("\n===== CUSTOMER BILL HISTORY =====");

        for (Bill bill : customerBills) {

            double total =billingService.calculateTotal(bill.getItems());

            System.out.println(
                bill.getBillId() + " - Rs." + total
            );
        }

        System.out.print("\nEnter Bill ID to view details: ");
        int billId = Integer.parseInt(sc.nextLine());
        // Enter chesina Bill ID ni find chesthunnam.
        Bill selectedBill = billingService.findBill(billId);

        if (selectedBill == null ||
            !selectedBill.getCustomer().getEmail().equalsIgnoreCase(email)) {

            System.out.println("Invalid Bill ID!");
            return;
        }

        displayBill(selectedBill);
    }


    // GENERATE INVOICE MENU
    public static void generateInvoiceMenu() {

        // Invoice generate cheyyadaniki customer email aduguthunnam.
        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();

        Customer customer = billingService.findCustomerByEmail(email);

        if (customer == null) {

            System.out.println("Customer not found!");
            return;
        }

        // Customer ki sambandhinchina bills retrieve chesthunnam.
        ArrayList<Bill> customerBills =
            billingService.getCustomerBills(email);

        if (customerBills.isEmpty()) {

            System.out.println("No bills available for this customer.");
            return;
        }

        System.out.println("\n===== AVAILABLE BILLS =====");

        for (Bill bill : customerBills) {

            double total =
                billingService.calculateTotal(bill.getItems());

            System.out.println(
                bill.getBillId() + " - Rs." + total
            );
        }

        // User nunchi Bill ID input teesukuntunnam.
        System.out.print("\nEnter Bill ID: ");
        int billId = Integer.parseInt(sc.nextLine());

        // Selected bill ni retrieve chesthunnam.
        Bill selectedBill = billingService.findBill(billId);

        if (selectedBill == null ||
            !selectedBill.getCustomer().getEmail().equalsIgnoreCase(email)) {

            System.out.println("Invalid Bill ID!");
            return;
        }

        // Selected bill nunchi invoice generate chesthunnam.
        Invoice invoice = billingService.generateInvoice(selectedBill);

        // Generated or already existing invoice display chesthunnam.
        displayInvoice(invoice);
    }


    // DISPLAY BILL DETAILS
    public static void displayBill(Bill bill) {

        System.out.println("\n========== BILL DETAILS ==========");

        System.out.println("Bill ID: " + bill.getBillId());
        System.out.println("Customer: " + bill.getCustomer().getCustomerName());
        System.out.println("Email: " + bill.getCustomer().getEmail());

        System.out.println("----------------------------------");

        for (BillItem item : bill.getItems()) {

            System.out.println(
                item.getProduct().getProductName() +
                " | Quantity: " + item.getQuantity() +
                " | Price: Rs." + item.getProduct().getPrice() +
                " | Subtotal: Rs." + item.getSubtotal()
            );
        }

        System.out.println("----------------------------------");

        double total =
            billingService.calculateTotal(bill.getItems());

        System.out.println("Total Amount: Rs." + total);

        System.out.println("==================================");
    }


    // DISPLAY INVOICE
    public static void displayInvoice(Invoice invoice) {

        Bill bill = invoice.getBill();

        System.out.println("\n========================================");
        System.out.println("              INVOICE");
        System.out.println("========================================");

        System.out.println("Invoice ID : " + invoice.getInvoiceId());
        System.out.println("Invoice Date: " + invoice.getFormattedDate());

        System.out.println("----------------------------------------");

        System.out.println("Bill ID     : " + bill.getBillId());
        System.out.println("Customer    : " + bill.getCustomer().getCustomerName());
        System.out.println("Email       : " + bill.getCustomer().getEmail());
        System.out.println("Phone       : " + bill.getCustomer().getPhoneNumber());

        System.out.println("----------------------------------------");

        System.out.printf("%-15s %-10s %-10s %-10s%n",
            "Product", "Quantity", "Price", "Subtotal");

        System.out.println("----------------------------------------");

        for (BillItem item : bill.getItems()) {

            System.out.printf("%-15s %-10d %-10.2f %-10.2f%n",
                item.getProduct().getProductName(),
                item.getQuantity(),
                item.getProduct().getPrice(),
                item.getSubtotal()
            );
        }

        System.out.println("----------------------------------------");

        double subtotal =
            billingService.calculateTotal(bill.getItems());

        double tax = subtotal * 0.05;

        double grandTotal = subtotal + tax;

        System.out.printf("Subtotal   : Rs. %.2f%n", subtotal);
        System.out.printf("Tax (5%%)   : Rs. %.2f%n", tax);
        System.out.printf("Grand Total: Rs. %.2f%n", grandTotal);

        System.out.println("========================================");
        System.out.println("          Thank You!");
        System.out.println("========================================");
    }
}

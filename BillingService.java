import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BillingService {

    // ADD CUSTOMER
    // Customer object nunchi name, phone number and email retrieve chesi
    // JDBC use chesi MySQL customers table lo insert chesthunnam.
    public void addCustomer(Customer customer) {

        String query = "INSERT INTO customers (customer_name, phone_number, email) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, customer.getCustomerName());
            pstmt.setString(2, customer.getPhoneNumber());
            pstmt.setString(3, customer.getEmail());

            pstmt.executeUpdate();

            System.out.println("Customer added successfully!");

        } catch (SQLException e) {
            System.out.println("Unable to add customer!");
            e.printStackTrace();
        }
    }


    // ADD PRODUCT
    // Product object nunchi product name and price retrieve chesi
    // MySQL products table lo insert chesthunnam.
    // Product ID ni MySQL AUTO_INCREMENT generate chesthundi.
    public void addProduct(Product product) {

        String query = "INSERT INTO products (product_name, price) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, product.getProductName());
            pstmt.setDouble(2, product.getPrice());

            pstmt.executeUpdate();

            System.out.println("Product added successfully!");

        } catch (SQLException e) {
            System.out.println("Unable to add product!");
            e.printStackTrace();
        }
    }


    // DISPLAY CUSTOMERS
    // MySQL customers table nunchi customer records retrieve chesi
    // ResultSet use chesi customer ID, name, email and phone number display chesthunnam.
    public void displayCustomers() {

        String query = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n===== CUSTOMER LIST =====");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("customer_id") + " - " +
                    rs.getString("customer_name") + " - " +
                    rs.getString("email") + " - " +
                    rs.getString("phone_number")
                );
            }

        } catch (SQLException e) {
            System.out.println("Unable to display customers!");
            e.printStackTrace();
        }
    }


    // DISPLAY PRODUCTS
    // MySQL products table nunchi product records retrieve chesi
    // product ID, name and price ni display chesthunnam.
    public void displayProducts() {

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n===== PRODUCT LIST =====");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("product_id") + " - " +
                    rs.getString("product_name") + " - Rs." +
                    rs.getDouble("price")
                );
            }

        } catch (SQLException e) {
            System.out.println("Unable to display products!");
            e.printStackTrace();
        }
    }


    // FIND CUSTOMER USING EMAIL
    // Main nunchi customer email receive chesi MySQL customers table lo search chesthunnam.
    // Matching record dorikithe database details tho Customer object create chesi return chesthunnam.
    public Customer findCustomerByEmail(String email) {

        String query = "SELECT * FROM customers WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    String customerName = rs.getString("customer_name");
                    String customerEmail = rs.getString("email");
                    String phoneNumber = rs.getString("phone_number");

                    return new Customer(customerName, customerEmail, phoneNumber);
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to find customer!");
            e.printStackTrace();
        }

        return null;
    }


    // FIND PRODUCT USING ID
    // Main nunchi product ID receive chesi MySQL products table lo search chesthunnam.
    // Matching product details dorikithe Product object create chesi return chesthunnam.
    public Product findProduct(int id) {

        String query = "SELECT * FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    int productId = rs.getInt("product_id");
                    String productName = rs.getString("product_name");
                    double price = rs.getDouble("price");

                    return new Product(productId, productName, price);
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to find product!");
            e.printStackTrace();
        }

        return null;
    }


    // CREATE NEW BILL
    // Main nunchi selected Customer object receive chesi customer email use chesthunnam.
    // MySQL customers table nunchi corresponding customer_id identify chesi bills table lo
    // new bill insert chesthunnam. AUTO_INCREMENT generate chesina bill ID retrieve chesi
    // Bill object create chesi return chesthunnam.
    public Bill createBill(Customer customer) {

        String query = "INSERT INTO bills (customer_id) " +
                       "SELECT customer_id FROM customers WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(
                     query, PreparedStatement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, customer.getEmail());

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {

                try (ResultSet rs = pstmt.getGeneratedKeys()) {

                    if (rs.next()) {

                        int billId = rs.getInt(1);

                        Bill bill = new Bill(billId, customer);

                        System.out.println("Bill created successfully!");

                        return bill;
                    }
                }
            } else {
                System.out.println("Customer not found!");
            }

        } catch (SQLException e) {
            System.out.println("Unable to create bill!");
            e.printStackTrace();
        }

        return null;
    }


    // GET CUSTOMER BILLS
    // Customer email use chesi bills and customers tables ni JOIN chesthunnam.
    // Matching customer ki unna bills retrieve chesi Bill objects create chesthunnam.
    // Prathi bill ki sambandhinchina product items kuda load chesi ArrayList lo return chesthunnam.
    public ArrayList<Bill> getCustomerBills(String email) {

        ArrayList<Bill> customerBills = new ArrayList<>();

        String query = "SELECT b.bill_id, c.customer_name, c.email, c.phone_number " +
                       "FROM bills b " +
                       "JOIN customers c ON b.customer_id = c.customer_id " +
                       "WHERE c.email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    int billId = rs.getInt("bill_id");

                    Customer customer = new Customer(
                        rs.getString("customer_name"),
                        rs.getString("email"),
                        rs.getString("phone_number")
                    );

                    Bill bill = new Bill(billId, customer);

                    loadBillItems(bill, con);

                    customerBills.add(bill);
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to retrieve customer bills!");
            e.printStackTrace();
        }

        return customerBills;
    }


    // FIND BILL USING BILL ID
    // Main nunchi bill ID receive chesi bills and customers tables ni JOIN chesthunnam.
    // Matching bill and customer details retrieve chesi Bill object create chesthunnam.
    // Aa bill ki sambandhinchina products and quantities kuda load chesthunnam.
    public Bill findBill(int billId) {

        String query = "SELECT b.bill_id, c.customer_name, c.email, c.phone_number " +
                       "FROM bills b " +
                       "JOIN customers c ON b.customer_id = c.customer_id " +
                       "WHERE b.bill_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, billId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    Customer customer = new Customer(
                        rs.getString("customer_name"),
                        rs.getString("email"),
                        rs.getString("phone_number")
                    );

                    Bill bill = new Bill(
                        rs.getInt("bill_id"),
                        customer
                    );

                    loadBillItems(bill, con);

                    return bill;
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to find bill!");
            e.printStackTrace();
        }

        return null;
    }


    // LOAD BILL ITEMS
    // Bill object and existing database connection receive chesthunnam.
    // bill_items and products tables ni JOIN chesi aa bill lo unna products retrieve chesthunnam.
    // Database lo save ayina original price and quantity use chesi BillItem objects create chesi
    // corresponding Bill object lo add chesthunnam.
    private void loadBillItems(Bill bill, Connection con) throws SQLException {

        String query = "SELECT bi.product_id, p.product_name, bi.quantity, bi.price " +
                       "FROM bill_items bi " +
                       "JOIN products p ON bi.product_id = p.product_id " +
                       "WHERE bi.bill_id = ?";

        try (PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, bill.getBillId());

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getDouble("price")
                    );

                    BillItem item = new BillItem(
                        product,
                        rs.getInt("quantity")
                    );

                    bill.addItem(item);
                }
            }
        }
    }


    // GENERATE INVOICE
    // Selected Bill object nunchi bill ID retrieve chesi invoices table lo search chesthunnam.
    // Already invoice generate ayyi unte duplicate invoice create cheyyakunda stop chesthunnam.
    // Invoice lekapothe new invoice insert chesi MySQL generated invoice ID tho Invoice object return chesthunnam.
    public Invoice generateInvoice(Bill bill) {

        String checkQuery = "SELECT invoice_id FROM invoices WHERE bill_id = ?";

        String insertQuery = "INSERT INTO invoices (bill_id) VALUES (?)";

        try (Connection con = DBConnection.getConnection()) {

            try (PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {

                checkStmt.setInt(1, bill.getBillId());

                try (ResultSet rs = checkStmt.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Invoice already generated for this bill!");
                        return null;
                    }
                }
            }

            try (PreparedStatement pstmt = con.prepareStatement(
                    insertQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {

                pstmt.setInt(1, bill.getBillId());

                int rowsInserted = pstmt.executeUpdate();

                if (rowsInserted > 0) {

                    try (ResultSet rs = pstmt.getGeneratedKeys()) {

                        if (rs.next()) {

                            int invoiceId = rs.getInt(1);

                            Invoice invoice = new Invoice(invoiceId, bill);

                            System.out.println("Invoice generated successfully!");

                            return invoice;
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to generate invoice!");
            e.printStackTrace();
        }

        return null;
    }


    // ADD ITEM TO BILL
    // Main nunchi selected Bill, Product and quantity receive chesthunnam.
    // Product price and quantity use chesi subtotal calculate chesthunnam.
    // Bill ID, product ID, quantity, price and subtotal ni bill_items table lo insert chesthunnam.
    // Insert successful ayyaka Bill object lo item add chesi database lo bill total update chesthunnam.
    public void addItemToBill(Bill bill, Product product, int quantity) {

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        String query = "INSERT INTO bill_items " +
                       "(bill_id, product_id, quantity, price, subtotal) " +
                       "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            double subtotal = product.getPrice() * quantity;

            pstmt.setInt(1, bill.getBillId());
            pstmt.setInt(2, product.getProductId());
            pstmt.setInt(3, quantity);
            pstmt.setDouble(4, product.getPrice());
            pstmt.setDouble(5, subtotal);

            pstmt.executeUpdate();

            bill.addItem(new BillItem(product, quantity));

            System.out.println("Product added to bill successfully!");

            updateBillTotal(bill.getBillId());

        } catch (SQLException e) {
            System.out.println("Unable to add product to bill!");
            e.printStackTrace();
        }
    }


    // UPDATE BILL TOTAL
    // Bill ID use chesi bill_items table lo unna anni subtotals SUM chesthunnam.
    // COALESCE use chesi items lekapothe total ni zero ga consider chesthunnam.
    // Calculated total amount ni corresponding bills table record lo update chesthunnam.
    public void updateBillTotal(int billId) {

        String query = "UPDATE bills SET total_amount = " +
                       "(SELECT COALESCE(SUM(subtotal), 0) " +
                       "FROM bill_items WHERE bill_id = ?) " +
                       "WHERE bill_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, billId);
            pstmt.setInt(2, billId);

            pstmt.executeUpdate();

            System.out.println("Bill total updated successfully!");

        } catch (SQLException e) {
            System.out.println("Unable to update bill total!");
            e.printStackTrace();
        }
    }



    // Database nunchi selected bill ki sambandhinchina products retrieve chesi
    // Bill object lo BillItems ga store chesthunnam.
    private void loadBillItems(Bill bill) {

        String query = "SELECT bi.product_id, bi.quantity, bi.price, " +
                       "p.product_name " +
                       "FROM bill_items bi " +
                       "JOIN products p ON bi.product_id = p.product_id " +
                       "WHERE bi.bill_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setInt(1, bill.getBillId());

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getDouble("price")
                    );

                    BillItem item = new BillItem(
                        product,
                        rs.getInt("quantity")
                    );

                    bill.addItem(item);
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to load bill items!");
            e.printStackTrace();
        }
    }



    // CALCULATE TOTAL BILL
    // Bill object nunchi vachina BillItem ArrayList receive chesthunnam.
    // Prathi BillItem subtotal retrieve chesi total ki add chesthunnam.
    // Final calculated bill amount ni return chesthunnam.
    public double calculateTotal(ArrayList<BillItem> items) {

        double total = 0;

        for (BillItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }
}

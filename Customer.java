
public class Customer {

    private String customerName;
    private String email;
    private String phoneNumber;

    // Customer object create chesinappudu details initialize chestham.
    public Customer(String customerName, String email, String phoneNumber) {

        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}

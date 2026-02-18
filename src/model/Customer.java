package model;
public class Customer {
    private String name;
    private int customerId;
    private String phone;
    private String licenseNum;

    public Customer(String name, int customerId, String phone, String licenseNum) {
        this.name = name;
        this.customerId = customerId;
        this.phone = phone;
        this.licenseNum = licenseNum;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "CustomerID: " + customerId + " Name: " + name +
                " Phone: " + phone + " License: " + licenseNum;
    }
}

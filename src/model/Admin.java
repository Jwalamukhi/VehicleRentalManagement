package model;
public class Admin {
    private String name;
    private int adminId;
    private String phone;

    public Admin(String name, int adminId, String phone) {
        this.name = name;
        this.adminId = adminId;
        this.phone = phone;
    }

    public String getName() { return name; }
    public int getAdminId() { return adminId; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "Admin ID: " + adminId + " Name: " + name + " Phone: " + phone;
    }
}

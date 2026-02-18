package model;
public class Booking {
    private int bookingId;
    private String startDate;
    private String endDate;
    private double totalAmt;
    private String status;
    private Customer customer;
    private Vehicle vehicle;

    public Booking(int bookingId, String startDate, String endDate,
                   double totalAmt, String status,
                   Customer customer, Vehicle vehicle) {
        this.bookingId = bookingId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmt = totalAmt;
        this.status = status;
        this.customer = customer;
        this.vehicle = vehicle;
    }

    public int getBookingId() { return bookingId; }
    public double getTotalAmt() { return totalAmt; }
    public Vehicle getVehicle() { return vehicle; }

    @Override
    public String toString() {
        return "BookingID:" + bookingId +
                " Customer:" + customer.getName() +
                " Vehicle:" + vehicle +
                " From:" + startDate + " To:" + endDate +
                " Amount:" + totalAmt +
                " Status:" + status;
    }
}

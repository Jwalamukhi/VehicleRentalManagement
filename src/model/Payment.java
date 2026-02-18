package model;
public class Payment {
    private int paymentId;
    private Booking booking;
    private String paidStatus;
    private double amount;
    private String paymentMethod;

    public Payment(int paymentId, Booking booking, String paidStatus,
                   double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.booking = booking;
        this.paidStatus = paidStatus;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return "PaymentID:" + paymentId +
                " BookingID:" + booking.getBookingId() +
                " Amount:" + amount +
                " Status:" + paidStatus +
                " Method:" + paymentMethod;
    }
}

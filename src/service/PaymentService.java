package service;

import model.Booking;
import model.Payment;

import java.util.*;

public class PaymentService {
    private List<Payment> payments = new ArrayList<>();
    private int idCounter = 1;

    public void makePayment(Booking booking, String method){
        Payment p = new Payment(idCounter++,booking,
                "PAID",booking.getTotalAmt(),method);

        payments.add(p);
        System.out.println("Payment successful");
    }

    public double getTotalRevenue(){
        double total=0;
        for(Payment p:payments){
            total+=p.getAmount();
        }
        return total;
    }
}

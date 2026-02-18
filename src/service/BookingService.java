package service;

import model.Booking;
import model.Customer;
import model.Vehicle;

import java.util.*;

public class BookingService {
    private List<Booking> bookings = new ArrayList<>();
    private int idCounter = 1;

    public Booking bookVehicle(Customer c, Vehicle v,
                               String start, String end, int days){

        double amount = days * v.getPricePerDay();
        Booking b = new Booking(idCounter++,start,end,amount,
                "CONFIRMED",c,v);

        bookings.add(b);
        v.setAvailability(false);

        System.out.println("Booking successful. BookingID: "+b.getBookingId());
        return b;
    }

    public void viewAllBookings(){
        for(Booking b: bookings){
            System.out.println(b);
        }
    }
}

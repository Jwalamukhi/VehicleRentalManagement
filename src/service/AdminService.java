package service;

public class AdminService {

    private VehicleService vehicleService;
    private BookingService bookingService;
    private PaymentService paymentService;

    public AdminService(VehicleService v,BookingService b,PaymentService p){
        this.vehicleService=v;
        this.bookingService=b;
        this.paymentService=p;
    }

    public void addVehicle(String type,String name,String vname,double price){
        vehicleService.addVehicle(type,name,vname,price);
    }

    public void viewAllBookings(){
        bookingService.viewAllBookings();
    }

    public void viewTotalRevenue(){
        System.out.println("Total Revenue: ₹"+paymentService.getTotalRevenue());
    }
}

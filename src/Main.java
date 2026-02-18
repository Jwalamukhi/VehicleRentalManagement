import model.Booking;
import model.Customer;
import service.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleService vehicleService = new VehicleService();
        CustomerService customerService = new CustomerService();
        BookingService bookingService = new BookingService();
        PaymentService paymentService = new PaymentService();
        AdminService adminService =
                new AdminService(vehicleService,bookingService,paymentService);

        while(true){
            System.out.println("\n1.Admin\n2.Customer\n3.Exit");
            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.println("1.Add Vehicle 2.View Bookings 3.View Revenue");
                    int a=sc.nextInt();

                    if(a==1){
                        sc.nextLine();
                        System.out.print("Type: ");
                        String type=sc.nextLine();
                        System.out.print("Brand: ");
                        String brand=sc.nextLine();
                        System.out.print("Vehicle name: ");
                        String vname=sc.nextLine();
                        System.out.print("Price per day: ");
                        double price=sc.nextDouble();
                        adminService.addVehicle(type,brand,vname,price);
                    }
                    else if(a==2){
                        adminService.viewAllBookings();
                    }
                    else if(a==3){
                        adminService.viewTotalRevenue();
                    }
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name=sc.nextLine();
                    System.out.print("Phone: ");
                    String phone=sc.nextLine();
                    System.out.print("License: ");
                    String lic=sc.nextLine();

                    Customer cust=customerService.registerCustomer(name,phone,lic);

                    vehicleService.viewAvailableVehicles();
                    System.out.print("Enter vehicle id: ");
                    int vid=sc.nextInt();
                    model.Vehicle v=vehicleService.getVehicleById(vid);

                    if(v==null){
                        System.out.println("Vehicle not available");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Start date: ");
                    String s=sc.nextLine();
                    System.out.print("End date: ");
                    String e=sc.nextLine();
                    System.out.print("Days: ");
                    int days=sc.nextInt();

                    Booking booking=bookingService.bookVehicle(cust,v,s,e,days);

                    sc.nextLine();
                    System.out.print("Payment method: ");
                    String method=sc.nextLine();
                    paymentService.makePayment(booking,method);
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}

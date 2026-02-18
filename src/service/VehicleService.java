package service;

import model.Vehicle;

import java.util.*;
public class VehicleService {
    private List<Vehicle> vehicles = new ArrayList<>();
    private int idCounter = 1;

    public void addVehicle(String type, String name, String vname, double price){
        vehicles.add(new Vehicle(idCounter++, type, name, vname, price, true));
        System.out.println("Vehicle added successfully");
    }

    public void viewAvailableVehicles(){
        for(Vehicle v : vehicles){
            if(v.isAvailable()){
                System.out.println(v);
            }
        }
    }

    public Vehicle getVehicleById(int id){
        for(Vehicle v: vehicles){
            if(v.getVehicleId()==id && v.isAvailable()){
                return v;
            }
        }
        return null;
    }
}

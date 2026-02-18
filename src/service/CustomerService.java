package service;

import model.Customer;
import java.util.*;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();
    private int idCounter = 1;

    public Customer registerCustomer(String name,String phone,String license){
        Customer c = new Customer(name,idCounter++,phone,license);
        customers.add(c);
        System.out.println("Customer registered. ID: "+c.getCustomerId());
        return c;
    }

    public Customer getCustomerById(int id){
        for(Customer c: customers){
            if(c.getCustomerId()==id) return c;
        }
        return null;
    }
}

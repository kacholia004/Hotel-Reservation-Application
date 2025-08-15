package org.example.hotel.api;

import org.example.hotel.model.Customer;
import org.example.hotel.model.IRoom;
import org.example.hotel.service.CustomerService;
import org.example.hotel.service.ReservationService;

import java.util.Collection;
import java.util.List;

public class AdminResource {
    private static final AdminResource INSTANCE = new AdminResource();
    private final CustomerService customerService = CustomerService.getInstance();
    private final ReservationService reservationService = ReservationService.getInstance();

    private AdminResource() {}
    public static AdminResource getInstance() { return INSTANCE; }

    public Customer getCustomer(String email) { return customerService.getCustomer(email); }
    public void addRoom(List<IRoom> rooms) { for (IRoom r : rooms) reservationService.addRoom(r); }
    public Collection<IRoom> getAllRooms() { return reservationService.getAllRooms(); }
    public Collection<Customer> getAllCustomers() { return customerService.getAllCustomers(); }
    public void displayAllReservations() { reservationService.printAllReservation(); }
}
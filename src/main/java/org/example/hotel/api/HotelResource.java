package org.example.hotel.api;

import org.example.hotel.model.Customer;
import org.example.hotel.model.IRoom;
import org.example.hotel.model.Reservation;
import org.example.hotel.service.CustomerService;
import org.example.hotel.service.ReservationService;

import java.util.Collection;
import java.util.Date;

public class HotelResource {
    private static final HotelResource INSTANCE = new HotelResource();
    private final CustomerService customerService = CustomerService.getInstance();
    private final ReservationService reservationService = ReservationService.getInstance();

    private HotelResource() {}
    public static HotelResource getInstance() { return INSTANCE; }

    public Customer getCustomer(String email) {
        return customerService.getCustomer(email);
    }

    public void createACustomer(String email, String firstName, String lastName) {
        customerService.addCustomer(email, firstName, lastName);
    }

    public IRoom getRoom(String roomNumber) {
        return reservationService.getARoom(roomNumber);
    }

    public Reservation bookARoom(String customerEmail, IRoom room, Date checkInDate, Date checkOutDate) {
        Customer c = customerService.getCustomer(customerEmail);
        if (c == null) throw new IllegalArgumentException("No customer with email: " + customerEmail);
        return reservationService.reserveARoom(c, room, checkInDate, checkOutDate);
    }

    public Collection<Reservation> getCustomersReservations(String customerEmail) {
        Customer c = customerService.getCustomer(customerEmail);
        if (c == null) return java.util.List.of();
        return reservationService.getCustomersReservation(c);
    }

    public Collection<IRoom> findARoom(Date checkIn, Date checkOut) {
        return reservationService.findRooms(checkIn, checkOut);
    }
}
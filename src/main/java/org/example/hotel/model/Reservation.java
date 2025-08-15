package org.example.hotel.model;

import java.util.Date;
import java.util.Objects;

public class Reservation {
    private final Customer customer;
    private final IRoom room;
    private final Date checkInDate;
    private final Date checkOutDate;

    public Reservation(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        if (customer == null || room == null || checkInDate == null || checkOutDate == null)
            throw new IllegalArgumentException("All reservation fields are required");
        if (!checkInDate.before(checkOutDate))
            throw new IllegalArgumentException("Check-in must be before check-out");
        this.customer = customer;
        this.room = room;
        this.checkInDate = new Date(checkInDate.getTime());
        this.checkOutDate = new Date(checkOutDate.getTime());
    }

    public Customer getCustomer() { return customer; }
    public IRoom getRoom() { return room; }
    public Date getCheckInDate() { return new Date(checkInDate.getTime()); }
    public Date getCheckOutDate() { return new Date(checkOutDate.getTime()); }

    @Override
    public String toString() {
        return String.format("Reservation{%s, %s, %s -> %s}",
                customer, room, checkInDate, checkOutDate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(customer, that.customer) &&
               Objects.equals(room, that.room) &&
               Objects.equals(checkInDate, that.checkInDate) &&
               Objects.equals(checkOutDate, that.checkOutDate);
    }

    @Override
    public int hashCode() { return Objects.hash(customer, room, checkInDate, checkOutDate); }
}
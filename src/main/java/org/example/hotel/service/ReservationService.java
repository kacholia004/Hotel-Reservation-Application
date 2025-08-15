package org.example.hotel.service;

import org.example.hotel.model.*;

import java.util.*;

public class ReservationService {
    private static final ReservationService INSTANCE = new ReservationService();
    private final Map<String, IRoom> rooms = new HashMap<>();
    private final Set<Reservation> reservations = new HashSet<>();

    private ReservationService() {}

    public static ReservationService getInstance() { return INSTANCE; }

    public void addRoom(IRoom room) {
        if (room == null) throw new IllegalArgumentException("Room required");
        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }

    public Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        if (!isRoomAvailable(room, checkInDate, checkOutDate)) {
            throw new IllegalArgumentException("Room " + room.getRoomNumber() + " is not available for the given dates.");
        }
        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(reservation);
        return reservation;
    }

    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<IRoom> available = new ArrayList<>();
        for (IRoom room : rooms.values()) {
            if (isRoomAvailable(room, checkInDate, checkOutDate)) {
                available.add(room);
            }
        }
        return available;
    }

    public Collection<Reservation> getCustomersReservation(Customer customer) {
        List<Reservation> out = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getCustomer().equals(customer)) {
                out.add(r);
            }
        }
        return out;
    }

    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    public Collection<IRoom> getAllRooms() {
        return Collections.unmodifiableCollection(rooms.values());
    }

    private boolean isRoomAvailable(IRoom room, Date checkInDate, Date checkOutDate) {
        for (Reservation r : reservations) {
            if (r.getRoom().equals(room) && datesOverlap(checkInDate, checkOutDate, r.getCheckInDate(), r.getCheckOutDate())) {
                return false;
            }
        }
        return true;
    }

    private boolean datesOverlap(Date start1, Date end1, Date start2, Date end2) {
        return start1.before(end2) && start2.before(end1);
    }
}
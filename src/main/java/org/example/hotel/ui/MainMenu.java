package org.example.hotel.ui;

import org.example.hotel.api.HotelResource;
import org.example.hotel.model.*;
import org.example.hotel.util.DateUtils;

import java.text.ParseException;
import java.util.*;

public class MainMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final HotelResource hotel = HotelResource.getInstance();

    public void start() {
        while (true) {
            printMainMenu();
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1": findAndReserve(); break;
                case "2": seeMyReservations(); break;
                case "3": createAccount(); break;
                case "4": new AdminMenu().start(); break;
                case "5": System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid option. Please enter 1-5.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Find and reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an account");
        System.out.println("4. Admin");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }

    private void findAndReserve() {
        try {
            System.out.print("Enter check-in date (MM/dd/yyyy): ");
            Date checkIn = DateUtils.parse(scanner.nextLine().trim());
            System.out.print("Enter check-out date (MM/dd/yyyy): ");
            Date checkOut = DateUtils.parse(scanner.nextLine().trim());

            if (!checkIn.before(checkOut)) {
                System.out.println("Check-in must be before check-out.");
                return;
            }

            Collection<IRoom> rooms = hotel.findARoom(checkIn, checkOut);
            if (rooms.isEmpty()) {
                System.out.println("No rooms available for those dates.");
                System.out.println("Searching recommended dates (+7 days)...");
                Date recIn = DateUtils.addDays(checkIn, 7);
                Date recOut = DateUtils.addDays(checkOut, 7);
                rooms = hotel.findARoom(recIn, recOut);
                if (rooms.isEmpty()) {
                    System.out.println("No recommended rooms available either.");
                    return;
                } else {
                    System.out.println("Recommended availability for " + DateUtils.format(recIn) + " -> " + DateUtils.format(recOut) + ":");
                    printRooms(rooms);
                    if (!confirm("Do you want to book for the recommended dates? (y/n): ")) return;
                    proceedBooking(recIn, recOut, rooms);
                    return;
                }
            }
            System.out.println("Available rooms:");
            printRooms(rooms);
            proceedBooking(checkIn, checkOut, rooms);
        } catch (ParseException pe) {
            System.out.println("Invalid date format. Please use MM/dd/yyyy.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void proceedBooking(Date checkIn, Date checkOut, Collection<IRoom> rooms) {
        if (!confirm("Would you like to book a room? (y/n): ")) return;
        boolean hasAccount = confirm("Do you have an account with us? (y/n): ");
        String email;
        if (!hasAccount) {
            System.out.println("Let's create an account.");
            createAccount();
        }
        System.out.print("Enter your email: ");
        email = scanner.nextLine().trim();
        Customer c = hotel.getCustomer(email);
        if (c == null) { System.out.println("No customer found. Please create an account first."); return; }

        System.out.print("Enter room number to reserve: ");
        String roomNo = scanner.nextLine().trim();
        IRoom room = hotel.getRoom(roomNo);
        if (room == null) { System.out.println("Room not found."); return; }

        try {
            Reservation res = hotel.bookARoom(email, room, checkIn, checkOut);
            System.out.println("Reservation successful:");
            System.out.println(res);
        } catch (Exception ex) {
            System.out.println("Could not book room: " + ex.getMessage());
        }
    }

    private void seeMyReservations() {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine().trim();
        Collection<Reservation> reservations = hotel.getCustomersReservations(email);
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            System.out.println("Your reservations:");
            for (Reservation r : reservations) System.out.println(r);
        }
    }

    private void createAccount() {
        try {
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            System.out.print("First name: ");
            String first = scanner.nextLine().trim();
            System.out.print("Last name: ");
            String last = scanner.nextLine().trim();
            hotel.createACustomer(email, first, last);
            System.out.println("Account created.");
        } catch (Exception e) {
            System.out.println("Could not create account: " + e.getMessage());
        }
    }

    private boolean confirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Please answer y/n.");
        }
    }

    private void printRooms(Collection<IRoom> rooms) {
        for (IRoom r : rooms) System.out.println(" - " + r);
    }
}
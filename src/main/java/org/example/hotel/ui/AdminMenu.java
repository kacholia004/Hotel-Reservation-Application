package org.example.hotel.ui;

import org.example.hotel.api.AdminResource;
import org.example.hotel.model.*;
import java.util.*;

public class AdminMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final AdminResource admin = AdminResource.getInstance();

    public void start() {
        while (true) {
            printMenu();
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1": seeAllCustomers(); break;
                case "2": seeAllRooms(); break;
                case "3": admin.displayAllReservations(); break;
                case "4": addRoom(); break;
                case "5": return;
                default: System.out.println("Invalid option. Please enter 1-5.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n----- ADMIN MENU -----");
        System.out.println("1. See all Customers");
        System.out.println("2. See all Rooms");
        System.out.println("3. See all Reservations");
        System.out.println("4. Add a Room");
        System.out.println("5. Back to Main Menu");
        System.out.print("Select an option: ");
    }

    private void seeAllCustomers() {
        var customers = admin.getAllCustomers();
        if (customers.isEmpty()) System.out.println("No customers yet.");
        else customers.forEach(System.out::println);
    }

    private void seeAllRooms() {
        var rooms = admin.getAllRooms();
        if (rooms.isEmpty()) System.out.println("No rooms yet.");
        else rooms.forEach(System.out::println);
    }

    private void addRoom() {
        List<IRoom> toAdd = new ArrayList<>();
        while (true) {
            System.out.print("Enter room number: ");
            String number = scanner.nextLine().trim();
            Double price = null;
            while (true) {
                System.out.print("Enter price per night (0 for free): ");
                try {
                    price = Double.parseDouble(scanner.nextLine().trim());
                    if (price < 0) throw new NumberFormatException();
                    break;
                } catch (NumberFormatException nfe) {
                    System.out.println("Please enter a valid non-negative number.");
                }
            }
            RoomType type = null;
            while (type == null) {
                System.out.print("Room type (1 for SINGLE, 2 for DOUBLE): ");
                String t = scanner.nextLine().trim();
                if ("1".equals(t)) type = RoomType.SINGLE;
                else if ("2".equals(t)) type = RoomType.DOUBLE;
                else System.out.println("Please enter 1 or 2.");
            }
            IRoom room = price == 0.0 ? new FreeRoom(number, type) : new Room(number, price, type);
            toAdd.add(room);
            if (!confirm("Add another room? (y/n): ")) break;
        }
        admin.addRoom(toAdd);
        System.out.println("Rooms added: " + toAdd.size());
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
}
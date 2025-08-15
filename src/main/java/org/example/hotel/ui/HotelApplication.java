package org.example.hotel.ui;

import org.example.hotel.api.AdminResource;
import org.example.hotel.model.*;

import java.util.List;

public class HotelApplication {
    public static void main(String[] args) {
        preloadTestData();
        new MainMenu().start();
    }

    private static void preloadTestData() {
        AdminResource admin = AdminResource.getInstance();
        admin.addRoom(List.of(
                new Room("100", 135.0, RoomType.SINGLE),
                new Room("200", 180.0, RoomType.DOUBLE),
                new FreeRoom("300", RoomType.SINGLE)
        ));
    }
}
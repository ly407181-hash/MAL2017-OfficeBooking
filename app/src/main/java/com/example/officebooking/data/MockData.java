package com.example.officebooking.data;

import com.example.officebooking.model.Booking;
import com.example.officebooking.model.Room;
import java.util.ArrayList;
import java.util.List;

public class MockData {
    public static List<Room> getAvailableRooms() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("1", "Room C", "Meeting Room"));
        rooms.add(new Room("2", "Room D", "Meeting Room"));
        rooms.add(new Room("3", "Seminar 1", "Seminar Room"));
        rooms.add(new Room("4", "Seminar 2", "Seminar Room"));
        return rooms;
    }

    public static List<Booking> getMyBookings() {
        List<Booking> list = new ArrayList<>();
        list.add(new Booking("Room C", "03 Dec 2026", "10:00 – 11:00", "Pending"));
        list.add(new Booking("Room A", "01 Dec 2026", "14:00 – 15:00", "Confirmed"));
        return list;
    }
}
package com.example.officebooking.model;

public class Booking {
    public final String roomName;
    public final String date;
    public final String time;
    public final String status; // "Pending" or "Confirmed"

    public Booking(String roomName, String date, String time, String status) {
        this.roomName = roomName;
        this.date = date;
        this.time = time;
        this.status = status;
    }
}
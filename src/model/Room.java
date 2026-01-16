package model;

public class Room {

    public int roomNumber;
    public String category; // Standard, Deluxe, Suite
    public double price;
    public boolean isBooked;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }
}

package model;

public class Booking {

    public int roomNumber;
    public String customerName;
    public double amountPaid;

    public Booking(int roomNumber, String customerName, double amountPaid) {
        this.roomNumber = roomNumber;
        this.customerName = customerName;
        this.amountPaid = amountPaid;
    }
}

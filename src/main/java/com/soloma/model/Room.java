package com.soloma.model;

public class Room {
    private int roomNo;
    private String address;
    private double price;

    public Room(int room_no, String address, double price) {
        setRoomNo(room_no);
        setAddress(address);
        setPrice(price);
    }

    public int getRoomNo() { return this.roomNo; }
    public void setRoomNo(int roomNo) { 
        if(roomNo < 0) { throw new IllegalArgumentException("roomNo cannot be negative"); }
        this.roomNo = roomNo; 
    }

    public String getAddress() { return this.address; }
    public void setAddress(String address) { this.address = address; }

    public double getPrice() { return this.price; }
    public void setPrice(double price) { 
        if(price < 0) { throw new IllegalArgumentException("price cannot be negative"); }
        this.price = price; 
    }
}
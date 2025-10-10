package com.soloma.model;

public class Room {
    private int roomNo;
    private String address;
    private int square;
    private double price;

    public Room(int roomNo, String address, int square, double price) {
        setRoomNo(roomNo);
        setAddress(address);
        setSquare(square);
        setPrice(price);
    }

    public int getRoomNo() { return this.roomNo; }
    public void setRoomNo(int roomNo) { 
        if(roomNo < 0) { throw new IllegalArgumentException("roomNo cannot be negative"); }
        this.roomNo = roomNo; 
    }

    public String getAddress() { return this.address; }
    public void setAddress(String address) { this.address = address; }

    public int getSquare() { return this.square; }
    public void setSquare(int square) { 
        if(square < 0) { throw new IllegalArgumentException("square cannot be negative"); }
        this.square = square; 
    }

    public double getPrice() { return this.price; }
    public void setPrice(double price) { 
        if(price < 0) { throw new IllegalArgumentException("price cannot be negative"); }
        this.price = price; 
    }
}
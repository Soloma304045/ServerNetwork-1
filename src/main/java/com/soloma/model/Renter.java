package com.soloma.model;

public class Renter {
    private int renterNo;
    private String address;
    private String name;

    public Renter(int renterNo, String address, String name) {
        setRenterNo(renterNo);
        setAddress(address);
        setName(name);
    }

    public int getRenterNo() { return this.renterNo; }
    public void setRenterNo(int renterNo) { 
        if(renterNo < 0) { throw new IllegalArgumentException("renterNo cannot be negative"); }
        this.renterNo = renterNo; 
    }

    public String getAddress() { return this.address; }
    public void setAddress(String address) { this.address = address; }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
}
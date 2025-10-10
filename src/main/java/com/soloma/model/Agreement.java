package com.soloma.model;

import java.time.LocalDate;

public class Agreement {
    private int agreementNo;
    private LocalDate dateStart;
    private LocalDate dateEnd;
    private int roomNo;
    private int renterNo;

    public Agreement(int agreementNo, LocalDate dateStart, LocalDate dateEnd, int roomNo, int renterNo) {
        setAgreementNo(agreementNo);
        this.dateStart = dateStart;
        setDateEnd(dateEnd);
        setRoomNo(roomNo);
        setRenterNo(renterNo);
    }

    public int getAgreementNo() { return this.agreementNo; }
    public void setAgreementNo(int agreementNo) { 
        if(agreementNo < 0) { throw new IllegalArgumentException("agreementNo cannot be negative"); }
        this.agreementNo = agreementNo; 
    }

    public LocalDate getDateStart() { return this.dateStart; }
    public void setDateStart(LocalDate dateStart) {
        if(this.dateEnd.isBefore(dateStart)) { throw new IllegalArgumentException("dateStart cannot be later then current dateEnd"); }
        this.dateStart = dateStart;
    }

    public LocalDate getDateEnd() { return this.dateEnd; }
    public void setDateEnd(LocalDate dateEnd) {
        if(this.dateStart.isAfter(dateEnd)) { throw new IllegalArgumentException("dateEnd cannot be before then current dateStart"); }
        this.dateEnd = dateEnd;
    }

    public int getRoomNo() { return this.roomNo; }
    public void setRoomNo(int roomNo) { 
        if(roomNo < 0) { throw new IllegalArgumentException("roomNo cannot be negative"); }
        this.roomNo = roomNo;
    }

    public int getRenterNo() { return this.renterNo; }
    public void setRenterNo(int renterNo) { 
        if(renterNo < 0) { throw new IllegalArgumentException("renterNo cannot be negative"); }
        this.renterNo = renterNo; 
    }
}
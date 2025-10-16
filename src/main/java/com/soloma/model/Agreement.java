package com.soloma.model;

import java.time.LocalDate;

public class Agreement {
    private int agreementNo;
    private LocalDate dateStart;
    private LocalDate dateEnd;
    private int roomId;
    private int renterId;

    public Agreement(int agreementNo, LocalDate dateStart, LocalDate dateEnd, int roomId, int renterId) {
        setAgreementNo(agreementNo);
        this.dateStart = dateStart;
        setDateEnd(dateEnd);
        setRoomId(roomId);
        setRenterId(renterId);
    }

    public int getAgreementNo() { return this.agreementNo; }
    public void setAgreementNo(int agreementNo) { 
        if (agreementNo < 0) { throw new IllegalArgumentException("agreementNo cannot be negative"); }
        this.agreementNo = agreementNo; 
    }

    public LocalDate getDateStart() { return this.dateStart; }
    public void setDateStart(LocalDate dateStart) {
        if (this.dateEnd != null && this.dateEnd.isBefore(dateStart)) { throw new IllegalArgumentException("dateStart cannot be later then current dateEnd"); }
        this.dateStart = dateStart;
    }

    public LocalDate getDateEnd() { return this.dateEnd; }
    public void setDateEnd(LocalDate dateEnd) {
        if (dateEnd != null && this.dateStart.isAfter(dateEnd)) { throw new IllegalArgumentException("dateEnd cannot be before then current dateStart"); }
        this.dateEnd = dateEnd;
    }

    public int getRoomId() { return this.roomId; }
    public void setRoomId(int roomId) { 
        if (roomId < 0) { throw new IllegalArgumentException("roomNo cannot be negative"); }
        this.roomId = roomId;
    }

    public int getRenterId() { return this.renterId; }
    public void setRenterId(int renterId) { 
        if (renterId < 0) { throw new IllegalArgumentException("renterNo cannot be negative"); }
        this.renterId = renterId; 
    }
}
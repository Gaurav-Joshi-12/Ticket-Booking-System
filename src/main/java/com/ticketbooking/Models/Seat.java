package com.ticketbooking.Models;

import java.time.LocalDateTime;

public class Seat {
    private int seatId;
    private int eventId;
    private String seatNo;
    private String seatStatus;
    private LocalDateTime createdAt;

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public String getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(String seatStatus) {
        this.seatStatus = seatStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Seat{" +
                "seatId=" + seatId +
                ", eventId=" + eventId +
                ", seatNo='" + seatNo + '\'' +
                ", seatStatus='" + seatStatus + '\'' +
                "}\n";
    }






}

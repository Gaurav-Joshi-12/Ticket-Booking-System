package com.ticketbooking.Models;

import java.time.LocalDateTime;

public class Event {
    private int eventId;
    private String eventName;
//    private Timestamp eventDate;
    private LocalDateTime eventDate;
    private int totalSeats;
    private LocalDateTime createdAt;

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

//    public Timestamp getEventDate() {
//        return eventDate;
//    }
        public LocalDateTime getEventDate() {
        return eventDate;
    }

//    public void setEventDate(Timestamp eventDate) {
//        this.eventDate = eventDate;
//    }

        public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }


    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    @Override
    public String toString(){
        return "Event : { eventId: "+eventId + " eventName : "+eventName+" eventDate: "+eventDate+" totalSeats "+totalSeats+"\n";
    }

}

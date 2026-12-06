package com.cca.moviebooking;

public class Seat {
    private final String seatNumber;
    private final boolean premium;
    private boolean booked;

    public Seat(String seatNumber, boolean premium) {
        this.seatNumber = seatNumber;
        this.premium = premium;
        this.booked = false;
    }

    public String getSeatNumber() { return seatNumber; }
    public boolean isPremium() { return premium; }
    public boolean isBooked() { return booked; }
    public void book() { booked = true; }

    @Override
    public String toString() {
        return seatNumber + (premium ? " (Premium)" : " (Standard)") + (booked ? " [BOOKED]" : " [AVAILABLE]");
    }
}

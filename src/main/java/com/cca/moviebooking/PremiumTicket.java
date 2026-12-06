package com.cca.moviebooking;

public class PremiumTicket extends Ticket {
    public PremiumTicket(String ticketId, Show show, Seat seat) {
        super(ticketId, show, seat);
    }

    @Override
    public double calculatePrice() { return 250.0; }

    @Override
    public String getCategory() { return "Premium"; }
}

package com.cca.moviebooking;

public class StandardTicket extends Ticket {
    public StandardTicket(String ticketId, Show show, Seat seat) {
        super(ticketId, show, seat);
    }

    @Override
    public double calculatePrice() { return 150.0; }

    @Override
    public String getCategory() { return "Standard"; }
}

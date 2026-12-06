package com.cca.moviebooking;

import java.util.UUID;

public class BookingService implements BookingOperations {
    @Override
    public Ticket bookTicket(Show show, String seatNumber) {
        Seat seat = show.findAvailableSeat(seatNumber);
        if (seat == null) return null;

        Ticket ticket;
        String ticketId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        if (seat.isPremium()) {
            ticket = new PremiumTicket(ticketId, show, seat);
        } else {
            ticket = new StandardTicket(ticketId, show, seat);
        }
        seat.book();
        return ticket;
    }
}

package com.cca.moviebooking;

public abstract class Ticket {
    protected final String ticketId;
    protected final Show show;
    protected final Seat seat;

    protected Ticket(String ticketId, Show show, Seat seat) {
        this.ticketId = ticketId;
        this.show = show;
        this.seat = seat;
    }

    public abstract double calculatePrice();
    public abstract String getCategory();

    public String getTicketId() { return ticketId; }
    public Seat getSeat() { return seat; }

    public void printTicket() {
        System.out.println("\n---------- TICKET ----------");
        System.out.println("Ticket ID : " + ticketId);
        System.out.println("Movie     : " + show.getMovie().getTitle());
        System.out.println("Theatre   : " + show.getTheatre().getName());
        System.out.println("Location  : " + show.getTheatre().getLocation());
        System.out.println("Show time : " + show.getShowTime());
        System.out.println("Seat      : " + seat.getSeatNumber());
        System.out.println("Category  : " + getCategory());
        System.out.printf("Amount    : Rs. %.2f%n", calculatePrice());
        System.out.println("----------------------------\n");
    }
}

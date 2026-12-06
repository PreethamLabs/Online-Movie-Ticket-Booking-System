package com.cca.moviebooking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Show {
    private final int id;
    private final Movie movie;
    private final Theatre theatre;
    private final String showTime;
    private final List<Seat> seats = new ArrayList<>();

    public Show(int id, Movie movie, Theatre theatre, String showTime) {
        this.id = id;
        this.movie = movie;
        this.theatre = theatre;
        this.showTime = showTime;
        // 8 standard seats and 4 premium seats for this sample application.
        for (int i = 1; i <= 8; i++) seats.add(new Seat("S" + i, false));
        for (int i = 1; i <= 4; i++) seats.add(new Seat("P" + i, true));
    }

    public int getId() { return id; }
    public Movie getMovie() { return movie; }
    public Theatre getTheatre() { return theatre; }
    public String getShowTime() { return showTime; }
    public List<Seat> getSeats() { return Collections.unmodifiableList(seats); }

    public Seat findAvailableSeat(String seatNumber) {
        return seats.stream()
                .filter(s -> s.getSeatNumber().equalsIgnoreCase(seatNumber) && !s.isBooked())
                .findFirst().orElse(null);
    }

    @Override
    public String toString() {
        return id + ". " + movie.getTitle() + " | " + theatre.getName() + " | " + showTime;
    }
}

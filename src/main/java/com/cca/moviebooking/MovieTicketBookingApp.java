package com.cca.moviebooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieTicketBookingApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Movie> movies = new ArrayList<>();
    private static final List<Theatre> theatres = new ArrayList<>();
    private static final List<Show> shows = new ArrayList<>();
    private static final List<Ticket> bookings = new ArrayList<>();
    private static final BookingOperations bookingService = new BookingService();

    public static void main(String[] args) {
        loadSampleData();
        System.out.println("====================================");
        System.out.println("     ONLINE MOVIE TICKET BOOKING");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            System.out.println("\n1. View movies\n2. View theatres\n3. View shows\n4. Book ticket\n5. View my bookings\n0. Exit");
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> displayMovies();
                case 2 -> displayTheatres();
                case 3 -> displayShows();
                case 4 -> bookTicket();
                case 5 -> displayBookings();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        System.out.println("Thank you for using the Movie Ticket Booking System!");
        scanner.close();
    }

    private static void loadSampleData() {
        Movie m1 = new Movie(1, "Interstellar", "Sci-Fi", 169);
        Movie m2 = new Movie(2, "Inception", "Thriller", 148);
        Movie m3 = new Movie(3, "3 Idiots", "Comedy/Drama", 170);
        movies.add(m1); movies.add(m2); movies.add(m3);

        Theatre t1 = new Theatre(1, "PVR Orion", "Rajajinagar, Bengaluru");
        Theatre t2 = new Theatre(2, "INOX Garuda", "Magrath Road, Bengaluru");
        theatres.add(t1); theatres.add(t2);

        shows.add(new Show(1, m1, t1, "10:30 AM"));
        shows.add(new Show(2, m2, t1, "02:30 PM"));
        shows.add(new Show(3, m3, t2, "06:30 PM"));
        shows.add(new Show(4, m1, t2, "09:30 PM"));
    }

    private static void displayMovies() {
        System.out.println("\n--- AVAILABLE MOVIES ---");
        movies.forEach(System.out::println);
    }

    private static void displayTheatres() {
        System.out.println("\n--- THEATRES ---");
        theatres.forEach(System.out::println);
    }

    private static void displayShows() {
        System.out.println("\n--- SHOWS ---");
        shows.forEach(System.out::println);
    }

    private static void bookTicket() {
        displayShows();
        int showId = readInt("Enter show ID: ");
        Show selectedShow = shows.stream().filter(s -> s.getId() == showId).findFirst().orElse(null);
        if (selectedShow == null) {
            System.out.println("Show not found.");
            return;
        }

        System.out.println("\n--- SEAT AVAILABILITY ---");
        selectedShow.getSeats().forEach(System.out::println);
        System.out.println("Enter an available seat number (example: S1 or P1).");
        System.out.print("Seat: ");
        String seatNumber = scanner.nextLine().trim();

        // Check availability and calculate the applicable ticket price before payment.
        Seat chosenSeat = selectedShow.findAvailableSeat(seatNumber);
        if (chosenSeat == null) {
            System.out.println("Seat is invalid or already booked.");
            return;
        }
        double amount = chosenSeat.isPremium() ? 250.0 : 150.0;

        System.out.println("\nChoose payment method: 1. UPI  2. Card");
        int paymentChoice = readInt("Choice: ");
        PaymentOperations payment;
        if (paymentChoice == 1) payment = new UpiPayment();
        else if (paymentChoice == 2) payment = new CardPayment();
        else {
            System.out.println("Invalid payment method. Booking cancelled.");
            return;
        }

        if (payment.pay(amount)) {
            Ticket ticket = bookingService.bookTicket(selectedShow, seatNumber);
            if (ticket != null) {
                bookings.add(ticket);
                System.out.println("Payment successful via " + payment.getPaymentMethod() + ". Booking confirmed!");
                ticket.printTicket();
            } else {
                System.out.println("Sorry, this seat is no longer available. Please select another seat.");
            }
        } else {
            System.out.println("Payment failed. Booking was not confirmed.");
        }
    }

    private static void displayBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\n--- MY BOOKINGS ---");
        bookings.forEach(Ticket::printTicket);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

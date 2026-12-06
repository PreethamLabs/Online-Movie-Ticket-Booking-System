# Online Movie Ticket Booking System (Java CCA Project)

A menu-driven Java application to view movies, theatres and show timings, select seats, make a simulated payment, and generate movie tickets.

## Concepts demonstrated
- **Encapsulation:** fields are private and accessed through methods.
- **Inheritance:** `StandardTicket` and `PremiumTicket` extend the abstract `Ticket` class.
- **Polymorphism:** `Ticket` references call overridden `calculatePrice()` and `getCategory()` methods; payment implementations are used through `PaymentOperations` references.
- **Abstraction:** `Ticket` is abstract and defines ticket-specific behavior.
- **Interfaces:** `BookingOperations` and `PaymentOperations` define booking and payment contracts.
- **Collections:** `ArrayList` stores movies, theatres, shows and bookings.

## Requirements
- JDK 17 or later

## Run the project
Open a terminal in the project root and run:

```bash
javac -d out src/main/java/com/cca/moviebooking/*.java
java -cp out com.cca.moviebooking.MovieTicketBookingApp
```

## Features
1. View available movies.
2. View theatres.
3. View show timings.
4. Display seat availability for a selected show.
5. Book standard or premium seats.
6. Choose simulated UPI or card payment.
7. Generate and view booking tickets.

## Important note
This is an academic console application. Payment is simulated; it does not connect to a real payment gateway. Data is stored in memory and resets when the application exits.

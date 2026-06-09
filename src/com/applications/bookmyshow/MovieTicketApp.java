package com.applications.bookmyshow;

class MovieTicketBooking {

    private volatile int availableSeats = 3;

    public synchronized void bookTicket(String customerName, int seats) {

        System.out.println(customerName + " is trying to book " + seats + " seat(s)");

        if (availableSeats >= seats) {

            System.out.println("Booking successful for " + customerName);

            availableSeats -= seats;

            System.out.println("Remaining Seats: " + availableSeats);

        } else {

            System.out.println("Sorry! Seats are not available for " + customerName);
        }

        System.out.println();
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}

class Customer extends Thread {

    MovieTicketBooking booking;
    String customerName;

    Customer(MovieTicketBooking booking, String customerName) {
        this.booking = booking;
        this.customerName = customerName;
    }

    public void run() {
        booking.bookTicket(customerName, 1);
    }
}

class SeatMonitor extends Thread {

    MovieTicketBooking booking;

    SeatMonitor(MovieTicketBooking booking) {
        this.booking = booking;
    }

    public void run() {

        while (booking.getAvailableSeats() > 0) {
            System.out.println("Monitor: Available Seats = "
                    + booking.getAvailableSeats());

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
        }

        System.out.println("Monitor: House Full!");
    }
}

public class MovieTicketApp {

    public static void main(String[] args) {

        MovieTicketBooking booking = new MovieTicketBooking();

        new SeatMonitor(booking).start();

        new Customer(booking, "Rahul").start();
        new Customer(booking, "Ravi").start();
        new Customer(booking, "Sita").start();
        new Customer(booking, "Ramesh").start();
        new Customer(booking, "Priya").start();
    }
}

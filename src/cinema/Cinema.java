package cinema;

import java.util.Scanner;

public class Cinema {

    // ─── Global State ────────────────────────────────────────────────────────
    static char[][] cinema;
    static int rows;
    static int seats;
    static int purchasedTickets = 0;
    static int currentIncome    = 0;

    // ─── Entry Point ─────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        rows = sc.nextInt();
        System.out.println("Enter the number of seats in each row:");
        seats = sc.nextInt();

        // Build the 2D seating array and fill with 'S' (available)
        cinema = new char[rows][seats];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < seats; j++) {
                cinema[i][j] = 'S';
            }
        }

        // ─── Main Menu Loop ───────────────────────────────────────────────
        while (true) {
            System.out.println("\n1. Show the seats");
            System.out.println("2. Buy a ticket");
            System.out.println("3. Statistics");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    printCinema();


                case 2:
                    buyTicket(sc);
                case 3:
                    showStatistics();
                case 0:
                {
                    System.out.println("Goodbye!");
                    return;
                }
                default: System.out.println("Invalid option. Please choose 0–3.");
            }
        }
    }

    // ─── Method 1: Print the Seating Grid ────────────────────────────────────
    static void printCinema() {
        System.out.println("\nCinema:");

        // Print column numbers header
        System.out.print("  ");
        for (int j = 1; j <= seats; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        // Print each row with row number
        for (int i = 0; i < rows; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < seats; j++) {
                System.out.print(cinema[i][j] + " ");
            }
            System.out.println();
        }
    }

    // ─── Method 2: Buy a Ticket ───────────────────────────────────────────────
    static void buyTicket(Scanner sc) {
        while (true) {
            System.out.println("\nEnter a row number:");
            int row = sc.nextInt();
            System.out.println("Enter a seat number in that row:");
            int seat = sc.nextInt();

            // Bounds check
            if (row < 1 || row > rows || seat < 1 || seat > seats) {
                System.out.println("\nWrong input!");
                continue;
            }

            // Already booked check
            if (cinema[row - 1][seat - 1] == 'B') {
                System.out.println("\nThat ticket has already been purchased!");
                continue;
            }

            // Calculate price for this specific seat
            int price = getTicketPrice(row);

            // Mark seat as booked
            cinema[row - 1][seat - 1] = 'B';

            // Update stats
            purchasedTickets++;
            currentIncome += price;

            System.out.println("\nTicket price: $" + price);
            break;
        }
    }

    // ─── Method 3: Show Statistics ────────────────────────────────────────────
    static void showStatistics() {
        int totalSeats   = rows * seats;
        double percentage = (double) purchasedTickets / totalSeats * 100;
        int totalIncome  = calculateTotalIncome();

        System.out.println("\nNumber of purchased tickets: " + purchasedTickets);
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Current income: $" + currentIncome);
        System.out.println("Total income: $"    + totalIncome);
    }

    // ─── Helper: Ticket Price for a Given Row ────────────────────────────────
    static int getTicketPrice(int row) {
        int totalSeats = rows * seats;

        if (totalSeats <= 60) {
            return 10; // All seats same price
        } else {
            int frontHalf = rows / 2;
            return (row <= frontHalf) ? 10 : 8;
        }
    }

    // ─── Helper: Calculate Maximum Possible Total Income ─────────────────────
    static int calculateTotalIncome() {
        int totalSeats = rows * seats;

        if (totalSeats <= 60) {
            return totalSeats * 10;
        } else {
            int frontHalf = rows / 2;
            int backHalf  = rows - frontHalf;
            return (frontHalf * seats * 10) + (backHalf * seats * 8);
        }
    }
}
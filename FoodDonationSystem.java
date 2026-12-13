import java.util.ArrayList;
import java.util.Scanner;

public class FoodDonationSystem {
    static class Donation {
        int id;
        String donor;
        String food;
        int quantity;
        String location;
        boolean claimed;

        Donation(int id, String donor, String food, int quantity, String location) {
            this.id = id;
            this.donor = donor;
            this.food = food;
            this.quantity = quantity;
            this.location = location;
            this.claimed = false;
        }

        void display() {
            System.out.println(
                "ID: " + id
                + " | Food: " + food
                + " | Quantity: " + quantity
                + " | Donor: " + donor
                + " | Location: " + location
                + " | Status: " + (claimed ? "Claimed" : "Available")
            );
        }
    }

    static ArrayList<Donation> donations = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Food Donation Management System ===");
            System.out.println("1. Add food donation");
            System.out.println("2. View available donations");
            System.out.println("3. Claim a donation");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addDonation();
                    break;
                case 2:
                    showDonations();
                    break;
                case 3:
                    claimDonation();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Please choose 1, 2, 3, or 4.");
            }
        }

        input.close();
    }

    static void addDonation() {
        System.out.print("Donor name: ");
        String donor = input.nextLine().trim();

        System.out.print("Food name: ");
        String food = input.nextLine().trim();

        System.out.print("Quantity (number of portions): ");
        int quantity = readInt();

        System.out.print("Pickup location: ");
        String location = input.nextLine().trim();

        if (donor.isEmpty() || food.isEmpty() || location.isEmpty() || quantity <= 0) {
            System.out.println("Please enter valid details and a quantity greater than 0.");
            return;
        }

        donations.add(new Donation(nextId++, donor, food, quantity, location));
        System.out.println("Donation added successfully.");
    }

    static void showDonations() {
        boolean found = false;

        System.out.println("\n--- Available Donations ---");
        for (Donation donation : donations) {
            if (!donation.claimed) {
                donation.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("There are no available donations.");
        }
    }

    static void claimDonation() {
        showDonations();
        System.out.print("Enter donation ID to claim: ");
        int id = readInt();

        for (Donation donation : donations) {
            if (donation.id == id && !donation.claimed) {
                donation.claimed = true;
                System.out.println("Donation claimed successfully. Contact the donor for pickup.");
                return;
            }
        }

        System.out.println("That ID was not found or the donation is already claimed.");
    }

    static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Please enter a number: ");
            input.nextLine();
        }

        int number = input.nextInt();
        input.nextLine();
        return number;
    }
}
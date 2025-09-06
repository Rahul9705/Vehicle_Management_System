package vehicles;

import java.util.Scanner;

public class Vehicle_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehicle v;   

        while (true) {
            System.out.println("\n=== Vehicle Management System ===");
            System.out.println("1. Create Car");
            System.out.println("2. Create Bike");
            System.out.println("3. Create Bus");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Reg No (10 chars): ");
                    String carReg = sc.next();
                    System.out.print("Enter Colour (RED/BLACK/WHITE/BLUE): ");
                    String carCol = sc.next();
                    System.out.print("Enter Brand: ");
                    String carBrand = sc.next();
                    System.out.print("Enter Car Type (Diesel/Petrol/CNG/Electric): ");
                    String carType = sc.next();
                    System.out.print("Enter No. of Seats (2-8): ");
                    int carSeats = sc.nextInt();

                    v = new Car(carReg, carCol, carBrand, carType, carSeats);
                    v.displayInfo();
                    break;

                case 2:
                    System.out.print("Enter Reg No (10 chars): ");
                    String bikeReg = sc.next();
                    System.out.print("Enter Colour (RED/BLACK/WHITE/BLUE): ");
                    String bikeCol = sc.next();
                    System.out.print("Enter Brand: ");
                    String bikeBrand = sc.next();
                    System.out.print("Enter Fuel Tank Capacity (ml): ");
                    int tank = sc.nextInt();

                    Bike b = new Bike(bikeReg, bikeCol, bikeBrand, tank);
                    v = b;  
                    v.displayInfo();

                    
                    while (true) {
                        System.out.println("\n--- Bike Menu ---");
                        System.out.println("1. Drive");
                        System.out.println("2. Show Fuel Status");
                        System.out.println("3. Back to Main Menu");
                        int ch = sc.nextInt();
                        if (ch == 1) b.drive();
                        else if (ch == 2) b.fuelStatus();
                        else break;
                    }
                    break;

                case 3:
                    System.out.print("Enter Reg No (10 chars): ");
                    String busReg = sc.next();
                    System.out.print("Enter Colour (RED/BLACK/WHITE/BLUE): ");
                    String busCol = sc.next();
                    System.out.print("Enter Brand: ");
                    String busBrand = sc.next();
                    System.out.print("Enter Total Seats (30-50): ");
                    int totalSeats = sc.nextInt();
                    System.out.println("Enter Booked seats : ");
                    int bookedSeats=sc.nextInt();

                    Bus bus = new Bus(busReg, busCol, busBrand, totalSeats,bookedSeats);
                    v = bus;   
                    v.displayInfo();

                    while (true) {
                        System.out.println("\n--- Bus Menu ---");
                        System.out.println("1. Book Seat");
                        System.out.println("2. Cancel Seat");
                        System.out.println("3. View Available Seats");
                        System.out.println("4. Back to Main Menu");
                        int ch = sc.nextInt();
                        if (ch == 1) bus.bookSeat();
                        else if (ch == 2) bus.cancelSeat();
                        else if (ch == 3) bus.Availableseats();
                        else break;
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

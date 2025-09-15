import java.util.Scanner;

abstract class Vehicle {
    protected String vehicleType;
    protected int farePerKm;

    public Vehicle(String vehicleType, int farePerKm) {
        this.vehicleType = vehicleType;
        this.farePerKm = farePerKm;
    }

    public abstract int calculateFare(int distance, boolean isReturn);

    public String getVehicleType() {
        return vehicleType;
    }

    public int getFarePerKm() {
        return farePerKm;
    }
}


class Bike extends Vehicle {
    public Bike() {
        super("Bike", 10); 
    }

    public int calculateFare(int distance, boolean isReturn) {
        int totalDistance = isReturn ? distance * 2 : distance;
        return totalDistance * farePerKm;
    }
}

class Auto extends Vehicle {
    public Auto() {
        super("Auto", 15); 
    }

    public int calculateFare(int distance, boolean isReturn) {
        int totalDistance = isReturn ? distance * 2 : distance;
        return totalDistance * farePerKm;
    }
}

class Car extends Vehicle {
    public Car() {
        super("Car", 20); 
    }

    public int calculateFare(int distance, boolean isReturn) {
        int totalDistance = isReturn ? distance * 2 : distance;
        return totalDistance * farePerKm;
    }
}


public class BookingSystem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Welcome to the Booking System");
        System.out.println("Choose a vehicle: 1. Bike  2. Auto  3. Car");

        int choice = scan.nextInt();
        Vehicle vehicle;

        switch (choice) {
            case 1:
                vehicle = new Bike();
                break;
            case 2:
                vehicle = new Auto();
                break;
            case 3:
                vehicle = new Car();
                break;
            default:
                System.out.println("Invalid choice.");
                scan.close();
                return;
        }

        System.out.print("Enter Start Point (in km): ");
        int start = scan.nextInt();

        System.out.print("Enter End Point (in km): ");
        int end = scan.nextInt();

        int distance = Math.abs(end - start);

        System.out.print("Do you want a return trip? (true/false): ");
        boolean isReturn = scan.nextBoolean();

        int totalFare = vehicle.calculateFare(distance, isReturn);
        int totalDistance = isReturn ? distance * 2 : distance;

        
        System.out.println("\n--- Booking Details ---");
        System.out.println("Vehicle Type: " + vehicle.getVehicleType());
        System.out.println("Fare Per Km: Rs:" + vehicle.getFarePerKm());
        System.out.println("Distance: " + distance + " km");
        System.out.println("Return Trip: " + isReturn);
        System.out.println("Total Distance Travelled: " + totalDistance + " km");
        System.out.println("Total Fare: Rs:" + totalFare);

        scan.close();
    }
}

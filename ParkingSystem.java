import java.util.Scanner;

interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

abstract class VehicleParking implements ParkingCharge {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + calculateCharge());
    }
}

class TwoWheeler extends VehicleParking {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        }
        return 2 * 20 + (parkingHours - 2) * 10;
    }
}

class FourWheeler extends VehicleParking {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        }
        return 2 * 50 + (parkingHours - 2) * 30;
    }
}

public class ParkingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter vehicle type (1-Two Wheeler, 2-Four Wheeler): ");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine();
        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        ParkingCharge pc;
        if (type == 1) {
            pc = new TwoWheeler(number, hours);
        } else {
            pc = new FourWheeler(number, hours);
        }
        pc.displayParkingDetails();
        sc.close();
    }
}

import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private final int totalSeats = 50;
    private boolean[] booked = new boolean[totalSeats + 1];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > totalSeats) {
            throw new IllegalArgumentException("Invalid seat number: " + seatNo + ". Valid range is 1 to " + totalSeats);
        }
        if (booked[seatNo]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked");
        }
        booked[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();
        String again;
        do {
            try {
                System.out.print("Enter seat number to reserve: ");
                int seat = sc.nextInt();
                r.reserveSeat(seat);
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Error: Incorrect input. Please enter a numeric seat number");
                sc.next();
            } finally {
                System.out.println("Transaction completed");
            }
            System.out.print("Do you want to continue (yes/no)? ");
            again = sc.next();
        } while (again.equalsIgnoreCase("yes"));
        sc.close();
    }
}

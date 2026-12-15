class BusReservation {
    private boolean seatBooked = false;
    private String bookedBy = null;
    private int successfulBookings = 0;

    void bookSeatUnsafe(String customer) {
        if (!seatBooked) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            seatBooked = true;
            bookedBy = customer;
            successfulBookings++;
            System.out.println(customer + " booked the seat");
        } else {
            System.out.println(customer + " - seat already booked by " + bookedBy);
        }
    }

    synchronized void bookSeatSafe(String customer) {
        if (!seatBooked) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            seatBooked = true;
            bookedBy = customer;
            successfulBookings++;
            System.out.println(customer + " booked the seat");
        } else {
            System.out.println(customer + " - seat already booked by " + bookedBy);
        }
    }

    int getSuccessfulBookings() {
        return successfulBookings;
    }

    void reset() {
        seatBooked = false;
        bookedBy = null;
        successfulBookings = 0;
    }
}

class Customer extends Thread {
    private BusReservation bus;
    private boolean safe;

    Customer(String name, BusReservation bus, boolean safe) {
        super(name);
        this.bus = bus;
        this.safe = safe;
    }

    public void run() {
        if (safe) {
            bus.bookSeatSafe(getName());
        } else {
            bus.bookSeatUnsafe(getName());
        }
    }
}

public class BusRaceCondition {
    static void simulate(BusReservation bus, boolean safe) throws InterruptedException {
        Customer c1 = new Customer("Customer-1", bus, safe);
        Customer c2 = new Customer("Customer-2", bus, safe);
        Customer c3 = new Customer("Customer-3", bus, safe);
        c1.start();
        c2.start();
        c3.start();
        c1.join();
        c2.join();
        c3.join();
        System.out.println("Number of customers who booked the same seat: " + bus.getSuccessfulBookings());
    }

    public static void main(String[] args) throws InterruptedException {
        BusReservation bus = new BusReservation();

        System.out.println("Without synchronization (race condition)");
        simulate(bus, false);

        bus.reset();

        System.out.println("\nWith synchronization");
        simulate(bus, true);
    }
}

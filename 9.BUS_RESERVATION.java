class BusReservation {
    private int totalSeats = 1;

    public void bookSeatUnsafe(String customerName, int seatsRequested) {
        System.out.println(customerName + " is checking seat availability...");

        if (totalSeats >= seatsRequested) {
            System.out.println(customerName + " sees " + totalSeats + " seat(s) available. Processing payment...");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            totalSeats -= seatsRequested;
            System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining seats: " + totalSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", not enough seats available. Remaining seats: " + totalSeats);
        }
    }

    public synchronized void bookSeatSafe(String customerName, int seatsRequested) {
        System.out.println(customerName + " is checking seat availability...");

        if (totalSeats >= seatsRequested) {
            System.out.println(customerName + " sees " + totalSeats + " seat(s) available. Processing payment...");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            totalSeats -= seatsRequested;
            System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining seats: " + totalSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", not enough seats available. Remaining seats: " + totalSeats);
        }
    }
}

class CustomerThread extends Thread {
    private final BusReservation reservationSystem;
    private final String customerName;
    private final int seatsToBook;
    private final boolean useSynchronization;

    public CustomerThread(BusReservation reservationSystem, String customerName, int seatsToBook, boolean useSynchronization) {
        this.reservationSystem = reservationSystem;
        this.customerName = customerName;
        this.seatsToBook = seatsToBook;
        this.useSynchronization = useSynchronization;
    }

    @Override
    public void run() {
        if (useSynchronization) {
            reservationSystem.bookSeatSafe(customerName, seatsToBook);
        } else {
            reservationSystem.bookSeatUnsafe(customerName, seatsToBook);
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== SIMULATION 1: WITHOUT SYNCHRONIZATION (RACE CONDITION) ===");
        BusReservation unsafeBus = new BusReservation();
        CustomerThread c1 = new CustomerThread(unsafeBus, "Customer A", 1, false);
        CustomerThread c2 = new CustomerThread(unsafeBus, "Customer B", 1, false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("\n=== SIMULATION 2: WITH SYNCHRONIZATION (THREAD-SAFE) ===");
        BusReservation safeBus = new BusReservation();
        CustomerThread c3 = new CustomerThread(safeBus, "Customer A", 1, true);
        CustomerThread c4 = new CustomerThread(safeBus, "Customer B", 1, true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();
        System.out.println("ANANYA");
        System.out.println("1WA25CS033");

    }
}

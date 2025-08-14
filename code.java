import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

class Vehicle {
    String number;
    LocalDateTime entryTime;

    Vehicle(String number) {
        this.number = number;
        this.entryTime = LocalDateTime.now();
    }
}

public class code{
    private int capacity;
    private Queue<Integer> freeSlots = new LinkedList<>();
    private HashMap<Integer, Vehicle> slotMap = new HashMap<>();

    code(int capacity) {
        this.capacity = capacity;
        for (int i = 1; i <= capacity; i++) {
            freeSlots.add(i);
        }
    }

    public void parkVehicle(String number) {
        if (freeSlots.isEmpty()) {
            System.out.println("Parking full!");
            return;
        }
        int slot = freeSlots.poll();
        slotMap.put(slot, new Vehicle(number));
        System.out.println("Vehicle " + number + " parked in slot " + slot);
    }

    public void exitVehicle(String number) {
        int foundSlot = -1;
        for (Map.Entry<Integer, Vehicle> entry : slotMap.entrySet()) {
            if (entry.getValue().number.equalsIgnoreCase(number)) {
                foundSlot = entry.getKey();
                break;
            }
        }
        if (foundSlot == -1) {
            System.out.println("Vehicle not found!");
            return;
        }

        Vehicle v = slotMap.remove(foundSlot);
        freeSlots.add(foundSlot);

        long minutes = Duration.between(v.entryTime, LocalDateTime.now()).toMinutes();
        double fee = calculateFee(minutes);

        System.out.println("Vehicle " + v.number + " exited from slot " + foundSlot);
        System.out.println("Parked for " + minutes + " minutes. Fee: ₹" + fee);
    }

    private double calculateFee(long minutes) {
        // Simple fee calculation: ₹20 per hour, min 1 hour
        long hours = (long) Math.ceil(minutes / 60.0);
        if (hours == 0) hours = 1;
        return hours * 20;
    }

    public void showStatus() {
        System.out.println("Total slots: " + capacity);
        System.out.println("Free slots: " + freeSlots.size());
        System.out.println("Occupied slots: " + slotMap.size());
        for (Map.Entry<Integer, Vehicle> e : slotMap.entrySet()) {
            System.out.println("Slot " + e.getKey() + ": " + e.getValue().number +
                               " (since " + e.getValue().entryTime + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        code ps = new code(5); // capacity 5

        while (true) {
            System.out.println("\n1. Park Vehicle\n2. Exit Vehicle\n3. Show Status\n4. Quit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle number: ");
                    String num = sc.nextLine();
                    ps.parkVehicle(num);
                    break;
                case 2:
                    System.out.print("Enter vehicle number: ");
                    String exitNum = sc.nextLine();
                    ps.exitVehicle(exitNum);
                    break;
                case 3:
                    ps.showStatus();
                    break;
                case 4:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

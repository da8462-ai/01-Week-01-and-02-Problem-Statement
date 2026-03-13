import java.util.*;

public class Problem8 {

    static class Spot {
        String plate;
        long entryTime;
    }

    private Spot[] table = new Spot[500];

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % table.length;
    }

    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index] != null) {
            index = (index + 1) % table.length;
            probes++;
        }

        Spot s = new Spot();
        s.plate = plate;
        s.entryTime = System.currentTimeMillis();

        table[index] = s;

        System.out.println("Assigned spot #" + index + " (" + probes + " probes)");
    }

    public void exitVehicle(String plate) {

        for (int i = 0; i < table.length; i++) {
            if (table[i] != null && table[i].plate.equals(plate)) {

                long duration = (System.currentTimeMillis() - table[i].entryTime)/1000;

                System.out.println("Spot #" + i + " freed, duration " + duration + "s");

                table[i] = null;
                return;
            }
        }
    }

    public static void main(String[] args) {

        Problem8 lot = new Problem8();

        lot.parkVehicle("ABC1234");
        lot.parkVehicle("ABC1235");

        lot.exitVehicle("ABC1234");
    }
}
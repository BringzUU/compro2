import java.util.Scanner;

public class SlotReservation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int slotCount = input.nextInt();
        int capacity = input.nextInt();
        int requestCount = input.nextInt();

        int[] primary = new int[slotCount + 1];
        int[] overflow = new int[slotCount + 1];
        StringBuilder output = new StringBuilder();

        for (int request = 0; request < requestCount; request++) {
            int slot = input.nextInt();
            if (primary[slot] < capacity) {
                primary[slot]++;
                output.append("1\n");
            } else {
                overflow[slot]++;
                output.append("2\n");
            }
        }

        appendSlots(output, primary);
        appendSlots(output, overflow);
        System.out.print(output);
    }

    private static void appendSlots(StringBuilder output, int[] slots) {
        output.append(slots[1]);
        for (int slot = 2; slot < slots.length; slot++) {
            output.append(' ').append(slots[slot]);
        }
        output.append('\n');
    }
}

import java.util.ArrayList;
import java.util.Scanner;

public class Task17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read initial number of elements
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        // Read the list elements
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Read number of queries
        int q = sc.nextInt();
        sc.nextLine(); // consume the leftover newline

        // Process each query
        for (int i = 0; i < q; i++) {
            String command = sc.nextLine().trim(); // "Insert" or "Delete"

            if (command.equals("Insert")) {
                String[] parts = sc.nextLine().split(" ");
                int index = Integer.parseInt(parts[0]);
                int value = Integer.parseInt(parts[1]);
                list.add(index, value); // insert value at index
            } else if (command.equals("Delete")) {
                int index = Integer.parseInt(sc.nextLine());
                list.remove(index); // remove element at index
            }
        }

        // Print the modified list
        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}

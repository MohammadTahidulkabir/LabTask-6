import java.util.ArrayList;
import java.util.Scanner;

public class Task28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // number of lines
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        // Read each line
        for (int i = 0; i < n; i++) {
            int numCount = sc.nextInt(); // number of integers in this line
            ArrayList<Integer> currentLine = new ArrayList<>();
            for (int j = 0; j < numCount; j++) {
                currentLine.add(sc.nextInt());
            }
            lines.add(currentLine);
        }

        int q = sc.nextInt(); // number of queries

        // Process each query
        for (int i = 0; i < q; i++) {
            int lineIndex = sc.nextInt() - 1; // convert to 0-based
            int position = sc.nextInt() - 1;  // convert to 0-based

            if (lineIndex < 0 || lineIndex >= lines.size() ||
                position < 0 || position >= lines.get(lineIndex).size()) {
                System.out.println("ERROR!");
            } else {
                System.out.println(lines.get(lineIndex).get(position));
            }
        }

        sc.close();
    }
}

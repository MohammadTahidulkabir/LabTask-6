import java.util.Scanner;

public class Task29 {

    public static boolean canWin(int leap, int[] game) {
        return canWinFromPosition(0, leap, game);
    }

    private static boolean canWinFromPosition(int i, int leap, int[] game) {
        int n = game.length;

        // Base cases
        if (i >= n) return true;        // jumped off the end
        if (i < 0 || game[i] == 1) return false; // out of bounds or blocked

        // Mark current position as visited
        game[i] = 1;

        // Explore moves: forward, jump, backward
        return canWinFromPosition(i + 1, leap, game) ||
               canWinFromPosition(i + leap, leap, game) ||
               canWinFromPosition(i - 1, leap, game);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt(); // number of queries

        for (int t = 0; t < q; t++) {
            int n = sc.nextInt();
            int leap = sc.nextInt();
            int[] game = new int[n];
            for (int i = 0; i < n; i++) {
                game[i] = sc.nextInt();
            }

            boolean result = canWin(leap, game);
            System.out.println(result ? "YES" : "NO");
        }

        sc.close();
    }
}

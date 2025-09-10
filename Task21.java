import java.util.Arrays;
import java.util.Scanner;

public class Task21 {

    // Function to check if two strings are anagrams
    public static boolean isAnagram(String a, String b) {
        // Convert to lowercase
        a = a.toLowerCase();
        b = b.toLowerCase();

        // If lengths are different, they cannot be anagrams
        if (a.length() != b.length()) {
            return false;
        }

        // Convert to char arrays and sort
        char[] arrA = a.toCharArray();
        char[] arrB = b.toCharArray();
        Arrays.sort(arrA);
        Arrays.sort(arrB);

        // Check if sorted arrays are equal
        return Arrays.equals(arrA, arrB);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();

        if (isAnagram(a, b)) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }

        sc.close();
    }
}

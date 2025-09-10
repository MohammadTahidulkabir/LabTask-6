import java.math.BigInteger;
import java.util.Scanner;

public class Task22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read input numbers as strings and convert to BigInteger
        BigInteger a = new BigInteger(sc.nextLine());
        BigInteger b = new BigInteger(sc.nextLine());
        
        // Add and multiply
        BigInteger sum = a.add(b);
        BigInteger product = a.multiply(b);
        
        // Print results
        System.out.println(sum);
        System.out.println(product);
        
        sc.close();
    }
}

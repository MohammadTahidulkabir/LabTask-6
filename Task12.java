import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.Scanner;

public class Task12 {
    public static String findDay(int month, int day, int year) {
        LocalDate date = LocalDate.of(year, month, day);
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        return dayOfWeek.toString(); // returns day in UPPERCASE
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int month = scanner.nextInt();
        int day = scanner.nextInt();
        int year = scanner.nextInt();
        
        String result = findDay(month, day, year);
        System.out.println(result);
        
        scanner.close();
    }
}

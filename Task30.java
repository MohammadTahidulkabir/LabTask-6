import java.util.*;

// Provided abstract class
abstract class Book {
    String title;
    abstract void setTitle(String s);
    String getTitle() {
        return title;
    }
}

// Your implementation of MyBook
class MyBook extends Book {
    @Override
    void setTitle(String s) {
        this.title = s;  // set the title
    }
}

// Main class to run the program
public class Task30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String title = sc.nextLine();
        
        Book myBook = new MyBook(); // create instance of MyBook
        myBook.setTitle(title);     // set the title
        
        System.out.println("The title is: " + myBook.getTitle());
        sc.close();
    }
}

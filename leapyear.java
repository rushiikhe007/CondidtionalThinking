import java.time.Year;
import java.util.Scanner;

public class leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the year:");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("The year is leap");
        } else {
            System.out.println("Not a leap year");
        }

        if (Year.of(year).isLeap()) {
            System.out.println("The year is leap");
        } else {
            System.out.println("Not a leap");
        }
    }
}
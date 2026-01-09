import java.util.Scanner;

public class maxnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number1 and number2:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("Num1 is greater");
        } else {
            System.out.println("Num2 is greater");
        }
    }
}

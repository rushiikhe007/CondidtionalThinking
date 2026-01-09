import java.util.Scanner;

public class sumofn {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        int sum = 0;

        if (num >= 1) {
            for (int i = 1; i <= num; i++) {
                sum = sum + i;
                // System.out.println(sum);
            }
        } else {
            System.out.println("ENter the valid number");
        }
        System.out.println("The sum of the n natural numbers is: " + sum);

    }

}

import java.util.Scanner;

public class whileloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        int sum = 0;
        int i = 0;
        if (num >= 1) {
            while (i <= num) {
                sum = sum + i;
                i++;
            }
        } else {
            System.out.println("Enter the natural number");
        }
        System.out.println("The sum of n natural numers is: " + sum);
    }
}

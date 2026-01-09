import java.util.Scanner;

public class threenummax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the 3 numbers to be checked:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        // int max = 0;
        int min;

        // if (num1 >= num2) {
        // if (num1 >= num3) {
        // max = num1;

        // } else {
        // min = num2;
        // }
        // } else {
        // if (num2 >= num3) {
        // max = num2;
        // } else {
        // max = num3;
        // }
        // }

        // if (num1 >= num2 && num1 >= num3) {
        // System.out.println("Num1 is greter");
        // }
        // if (num2 >= num1 && num2 >= num3) {
        // System.out.println("Num2 is greter");
        // } else {
        // System.out.println("Num3 is greter");
        // }

        int max = (num1 >= num2) ? ((num1 >= num3) ? num1 : num3) : ((num2 >= num3) ? num2 : num3);
        System.out.println("The largest number is " + max);
    }
}

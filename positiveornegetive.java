import java.util.Scanner;

public class positiveornegetive {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // try {
        // System.out.println("Enter the number:");
        // int num = sc.nextInt();
        // if (num > 0) {
        // System.out.println("the number is positive: " + num);
        // } else if (num == 0) {
        // System.out.println("The number is zero: " + num);
        // } else {
        // System.out.println("The number is negetive: " + num);
        // }
        // } catch (Exception e) {
        // System.out.println("Attention!!Wrong number");
        // }

        // int[] arr = new int[3];
        // System.out.println("Enter the three numbers to be checked: ");
        // arr[0] = sc.nextInt();
        // arr[1] = sc.nextInt();
        // arr[2] = sc.nextInt();

        // int positive = 0;
        // int negative = 0;
        // int zero = 0;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > 0) {
        // positive = arr[i];
        // } else if (arr[i] < 0) {
        // negative = arr[i];
        // } else {
        // zero = arr[i];
        // }
        // }
        // System.out.println("The positive is " + positive + " The negative is " +
        // negative + " The zero is " + zero);

        int positive = 0;
        int negative = 0;
        int zero = 0;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            int num = sc.nextInt();

            if (num > 0) {
                positive = num;
            } else if (num < 0) {
                negative = num;
            } else {
                zero = num;
            }
        }
        System.out.println("positive " + positive + "Negtaive " + negative + "Zero " + zero);
    }
}
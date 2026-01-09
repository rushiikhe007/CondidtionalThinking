import java.util.Scanner;

public class multiplyofn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num: ");
        int num = sc.nextInt();
        int mul = 1;
        if (num >= 1) {
            for (int i = 1; i <= num; i++) {
                mul = mul * i;
            }
        }
        System.out.println("The multiplication of the n number is " + mul);

    }
}
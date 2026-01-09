import java.util.Scanner;

public class numsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        while (true) {
            String input = sc.next();

            if (input.equalsIgnoreCase("X")) {
                break;
            }

            int num = Integer.parseInt(input);
            sum = sum + num;

        }
        System.out.println("The sum is " + sum);

    }

}

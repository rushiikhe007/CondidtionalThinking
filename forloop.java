import java.util.Scanner;

public class forloop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();

        if (num >= 1) {
            for (int i = 0; i < num; i++) {
                System.out.println(i + 1);
            }
        } else {
            System.out.println("Enter the valid number");
        }

    }

}

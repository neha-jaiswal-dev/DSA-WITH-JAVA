
import java.util.Scanner;

public class PowerOfNumbers {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();

        if (A <= 0 || B < 0) {
            System.out.println("Please give a valid number");
            return;
        }

        long result = 1;

        while (B > 0) {

            if (B % 2 != 0) {
                result = result * A;
            }

            A = A * A;
            B = B / 2;
        }

        System.out.println(result);
    }
}

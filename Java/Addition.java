
import java.util.Scanner;

public class Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int m = sc.nextInt();

        System.out.print("Enter second number: ");
        int n = sc.nextInt();

        int sum = m+n;

        System.out.println("Sum = " + sum);
    }
}

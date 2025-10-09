import java.util.Scanner;

public class class3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Input first number: 18");
        double num1 = sc.nextDouble();

        System.out.print("Input second number: ");
        double num2 = sc.nextDouble();

        // Check condition
        boolean result = (num1 > 0 && num1 < 1) && (num2 > 0 && num2 < 1);

        // Output
        System.out.println(result);

        sc.close();
    }
}

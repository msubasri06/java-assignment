import java.util.Scanner;

public class class3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input the first number (25-75): ");
        int num1 = sc.nextInt();

        System.out.print("Input the second number (25-75): ");
        int num2 = sc.nextInt();

        // Extract digits
        int num1Tens = num1 / 10;
        int num1Ones = num1 % 10;

        int num2Tens = num2 / 10;
        int num2Ones = num2 % 10;

        // Check common digit
        boolean result = (num1Tens == num2Tens || num1Tens == num2Ones ||
                          num1Ones == num2Tens || num1Ones == num2Ones);

        System.out.println("Result: " + result);
    }
}

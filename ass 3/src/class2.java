import java.util.Scanner;

public class class2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Input first number: 25");
        int num1 = sc.nextInt();

        System.out.print("Input second number: 32");
        int num2 = sc.nextInt();

        System.out.print("Input third number: 31");
        int num3 = sc.nextInt();

        System.out.print("Input fourth number: 18");
        int num4 = sc.nextInt();

        // Check if all four are equal
        if (num1 == num2 && num2 == num3 && num3 == num4) {
            System.out.println("Numbers are equal!");
        } else {
            System.out.println("Numbers are not equal!");
        }

        sc.close();
    }
}

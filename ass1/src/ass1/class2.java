package ass1;  // keep only if file is inside folder 'ass1'

import java.util.Scanner;

public class class2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.nextLine();

        // Convert Hex to Decimal
        int decimal = Integer.parseInt(hex, 16);

        // Convert Decimal to Octal
        String octal = Integer.toOctalString(decimal);

        System.out.println("Equivalent of octal number is: " + octal);
    }
}

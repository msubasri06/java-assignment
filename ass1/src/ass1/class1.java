package ass1;  // only if your file is inside folder 'ass1'

import java.util.Scanner;

public class class1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.nextLine();

        // Convert Hex to Decimal
        int decimal = Integer.parseInt(hex, 16);

        // Convert Decimal to Binary
        String binary = Integer.toBinaryString(decimal);

        System.out.println("Equivalent Binary Number is: " + binary);
    }
}

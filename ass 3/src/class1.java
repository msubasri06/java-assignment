public class class1{
    public static void main(String[] args) {
        // a) (101 + 0) / 3
        int resultA = (101 + 0) / 3;
        
        // b) 3.0e-6 * 10000000.1
        double resultB = 3.0e-6 * 10000000.1;
        
        // c) true && true
        boolean resultC = true && true;
        
        // d) false && true
        boolean resultD = false && true;
        
        // e) (false && false) || (true && true)
        boolean resultE = (false && false) || (true && true);
        
        // f) (false || false) && (true && true)
        boolean resultF = (false || false) && (true && true);

        // Printing results
        System.out.println("(101 + 0) / 3 -> " + resultA);
        System.out.println("(3.0e-6 * 10000000.1) -> " + resultB);
        System.out.println("(true && true) -> " + resultC);
        System.out.println("(false && true) -> " + resultD);
        System.out.println("((false && false) || (true && true)) -> " + resultE);
        System.out.println("((false || false) && (true && true)) -> " + resultF);
    }
}

import java.util.Scanner;

public class main {

    // Prime Number Function
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // Sum of Natural Numbers Function
    public static int sumNatural(int n) {
        return n * (n + 1) / 2;
    }

    // Binary Conversion Function
    public static String toBinary(int n) {
        return Integer.toBinaryString(n);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Check Prime Number");
        System.out.println("2. Sum of Natural Numbers");
        System.out.println("3. Convert to Binary");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        switch (choice) {

            case 1:
                if (isPrime(num))
                    System.out.println(num + " is a Prime Number");
                else
                    System.out.println(num + " is NOT a Prime Number");
                break;

            case 2:
                System.out.println("Sum of first " + num + " natural numbers = " + sumNatural(num));
                break;

            case 3:
                System.out.println("Binary value of " + num + " = " + toBinary(num));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
import java.util.Scanner;

class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int reverse = 0;

        while (num != 0) {

            // Extract the last digit
            int digit = num % 10;

            // Build the reversed number
            reverse = reverse * 10 + digit;

            // Remove the last digit
            num = num / 10;
        }

        System.out.println("Reverse = " + reverse);

        sc.close();
    }
}
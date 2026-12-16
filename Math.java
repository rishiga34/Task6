import java.util.Scanner;
public class Math{

    static int factorial(int n) {
        if(n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;
        int reverse = 0;
        int count = 0;
        int arm = 0;


        while(temp > 0) {

            int digit = temp % 10;

            sum = sum + digit;

            reverse = reverse * 10 + digit;

            count++;

            arm = arm + (digit * digit * digit);

            temp = temp / 10;
        }


        boolean palindrome = (num == reverse);

        boolean armstrong = (num == arm);

        int factors = 0;

        for(int i = 1; i <= num; i++) {
            if(num % i == 0) {
                factors++;
            }
        }

        boolean prime = (factors == 2);


        int fact = factorial(sum);


        System.out.println("\n===== NUMBER ANALYSIS =====");

        System.out.println("Original Number: " + num);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);

        System.out.println("Palindrome: " + (palindrome ? "Yes" : "No"));
        System.out.println("Armstrong: " + (armstrong ? "Yes" : "No"));
        System.out.println("Prime: " + (prime ? "Yes" : "No"));

        System.out.println("Factorial of Digit Sum: " + fact);

        sc.close();
    }
}
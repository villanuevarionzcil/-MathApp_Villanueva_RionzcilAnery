import java.util.Scanner;

public class MathApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            // Display menu
            System.out.println("=== Math App Menu ===");
            System.out.println("1. Addition of two numbers");
            System.out.println("2. Subtraction of two numbers");
            System.out.println("3. Multiplication of two numbers");
            System.out.println("4. Division of two numbers");
            System.out.println("5. Factorial of a number");
            System.out.println("6. Power (x^y)");
            System.out.println("7. Sum of numbers 1 to N");
            System.out.println("8. Check if a number is prime");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    double add1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double add2 = sc.nextDouble();
                    System.out.println("Result: " + (add1 + add2));
                    break;
                case 2:
                    System.out.print("Enter first number: ");
                    double sub1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double sub2 = sc.nextDouble();
                    System.out.println("Result: " + (sub1 - sub2));
                    break;
                case 3:
                    System.out.print("Enter first number: ");
                    double mul1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double mul2 = sc.nextDouble();
                    System.out.println("Result: " + (mul1 * mul2));
                    break;
                case 4:
                    System.out.print("Enter first number: ");
                    double div1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double div2 = sc.nextDouble();
                    if(div2 != 0){
                        System.out.println("Result: " + (div1 / div2));
                    } else {
                        System.out.println("Error: Cannot divide by zero.");
                    }
                    break;
                case 5:
                    System.out.print("Enter a non-negative integer: ");
                    int n = sc.nextInt();
                    if(n >= 0){
                        System.out.println("Result: " + factorial(n));
                    } else {
                        System.out.println("Error: Factorial not defined for negative numbers.");
                    }
                    break;
                case 6:
                    System.out.print("Enter base number: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    double exponent = sc.nextDouble();
                    System.out.println("Result: " + Math.pow(base, exponent));
                    break;
                case 7:
                    System.out.print("Enter N: ");
                    int N = sc.nextInt();
                    if(N >= 1){
                        int sum = N * (N + 1) / 2;
                        System.out.println("Sum of numbers 1 to " + N + " is " + sum);
                    } else {
                        System.out.println("Error: N must be at least 1.");
                    }
                    break;
                case 8:
                    System.out.print("Enter a number: ");
                    int num = sc.nextInt();
                    if(num > 1){
                        if(isPrime(num)){
                            System.out.println(num + " is a prime number.");
                        } else {
                            System.out.println(num + " is not a prime number.");
                        }
                    } else {
                        System.out.println(num + " is not a prime number.");
                    }
                    break;
                case 0:
                    System.out.println("Thank you for using Math App. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from 0 to 8.");
            }
            
            if(choice != 0){
                System.out.print("\nDo you want to perform another computation? (yes/no): ");
                String again = sc.next();
                if(again.equalsIgnoreCase("no")){
                    System.out.println("Thank you for using Math App. Goodbye!");
                    break;
                }
            }
            System.out.println(); // blank line for readability
        } while(choice != 0);

        sc.close();
    }

    // Method to calculate factorial
    public static long factorial(int n){
        long fact = 1;
        for(int i = 1; i <= n; i++){
            fact *= i;
        }
        return fact;
    }

    // Method to check prime
    public static boolean isPrime(int n){
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}

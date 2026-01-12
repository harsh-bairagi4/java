package harsh;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // Take input from the user until he press x
        float result = 0;
        while (true){
            System.out.println("Choose the operator +,-,*,/,%");
            char op = in.next().trim().charAt(0);
            if ( op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
                System.out.println("Enter the first number");
                float num1 = in.nextFloat();
                System.out.println("Enter the second number");
                float num2 = in.nextFloat();
                if (op == '+') {
                    result = num1 + num2;
                }
                if (op == '-') {
                    result = num1 - num2;
                }
                if (op == '*') {
                    result = num1 * num2;
                }
                if (op == '/') {
                    if (num2 != 0) {
                        result = num1 / num2;
                    }
                }
                if (op == '%') {
                    result = num1 % num2;
                }
                System.out.println(result);
            }
            else if (op == 'x' || op == 'X'){
                break;
            }
            else {
                System.out.println("Invalid input");
            }
        }
    }
}

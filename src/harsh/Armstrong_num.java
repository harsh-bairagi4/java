package harsh;

import java.util.Scanner;

public class Armstrong_num {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.println("Enter the number");
        int num = in.nextInt();
        System.out.println(isArmstrong(num));
    }
    static boolean isArmstrong(int num){
        int original = num;
        int sum = 0;

        while (num > 0) {
            int rem = num % 10;
            num = num /10;
            sum = sum + rem*rem*rem;
        }
        return original == sum;


    }
}

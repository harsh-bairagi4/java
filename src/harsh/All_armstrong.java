package harsh;

import java.util.Scanner;

public class All_armstrong {
    public static void main(String[] args) {
    /*    Scanner in = new Scanner (System.in);
        System.out.println("Enter the number");
      int num = in.nextInt();*/
        for (int i= 100; i < 1000; i++) {
            if(isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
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
        // a number whose each digit cube sum gives you the number back


    }
}


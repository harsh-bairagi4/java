package harsh;

import java.util.Scanner;

public class Typecasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float num = input.nextFloat();
        System.out.println(num);
        // Here after writing the float in function ,I added integer in the
        // program but then also it prints the integer in float /decimal form
        // but the opposite of it e.g. int num = input.nextFloat(); cannot be performed.
        // so to do so you can use typecasting

//        int num1 = (int) (65.67f);
//        System.out.println(num1);

        // automatic type promotion in expressions
//        int a =257;
//        byte b =(byte) a;
//        System.out.println(b);

        byte a = 40;
        byte b = 50;
        byte c = 100;
        int d = a * b / c;

        System.out.println(d);

// Java automatically casted char as int
        int number= 'A';
        System.out.println(number);

    }
}

package harsh;

import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        System.out.println("Enter the roll no");
        Scanner input = new Scanner(System.in);
        int roll_no = input.nextInt();
        System.out.println("Your roll number is " + roll_no);
//        int a = 233_000_000;
//        System.out.println(a);

//        String name = input.next();
//        System.out.println(name);

        float marks = input.nextFloat();
        Scanner j = new Scanner(System.in);
        String name = j.next();
        System.out.println("Name:" + name);
        System.out.println(marks);
    }
}

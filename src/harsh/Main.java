package harsh;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       /* So this was our output part

        System.out.print("Hello World");
        System.out.println("My name is Harsh");
        */
//        Now we will see input part
        Scanner input = new Scanner(System.in);
        System.out.println("Write your full name");
        String name = input.nextLine();
        System.out.println(name);
//        System.out.println(input.nextLine());

    }
}
package harsh;

import java.util.Scanner;

public class AreaShape {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Choose the shape : Square, Rectangle, Circle, Triangle");
        String shape = in.next();
        switch (shape) {
            case "square" -> {
                System.out.println("Enter the side of the square");
                float side = in.nextFloat();
                float result = side * side;
                System.out.print("The area is:");
                System.out.println(result);
            }
            case "rectangle" -> {
                System.out.println("Enter the length of the rectangle");
                float length = in.nextFloat();
                System.out.println("Enter the breadth of the rectangle");
                float breadth = in.nextFloat();
                float result_2 = length * breadth;
                System.out.print("The area is:");
                System.out.println(result_2);
            }
            case "circle" -> {
                System.out.println("Enter the radius of the circle");
                int radius = in.nextInt();
                double result_3 = 3.14 * radius * radius;
                System.out.print("The area is:");
                System.out.println(result_3);
            }
            case "triangle" -> {
                System.out.println("Enter the value of the base");
                int base = in.nextInt();
                System.out.println("Enter the value of the height");
                int height = in.nextInt();
                double result_4 = 0.5 * base * height;
                System.out.print("The area is:");
                System.out.println(result_4);
            }
            default -> System.out.println("Invalid input");
        }
    }
}

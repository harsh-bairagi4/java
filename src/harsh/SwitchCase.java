package harsh;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        System.out.println("Enter the name of the fruit");
        Scanner in = new Scanner(System.in);
        String value = in.next();
        switch (value) {
            case "mango":
                System.out.println("King of fruits");
                break;
            case "apple":
                System.out.println("Red colour fruit");
                break;
            case "orange":
                System.out.println("Orange colour fruit");
                break;
            case "grapes":
                System.out.println("Small green fruit");
                break;
            default:
                System.out.println("Invalid input ");
                break;
        }
        // Enhanced way to print above things, is just by putting the pointer on switch and click alt + enter and some option will be displayed on the screen like enhance the code , which will make it short and change to previous one and convert to if-else case .
        switch (value) {
            case "mango" -> System.out.println("King of fruits");
            case "apple" -> System.out.println("Red colour fruit");
            case "orange" -> System.out.println("Orange colour fruit");
            case "grapes" -> System.out.println("Small green fruit");
            default -> System.out.println("Invalid input ");
        }

    }
}

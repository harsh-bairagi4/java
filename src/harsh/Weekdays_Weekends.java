package harsh;

import java.util.Scanner;

public class Weekdays_Weekends {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        int day = in.nextInt();
        switch (day){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekdays");
                break;
            case 6:
            case 7:
                System.out.println("Weekends");
                break;
            default:
                System.out.println("Invalid input");
        }
/*        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekdays");
            case 6, 7 -> System.out.println("Weekends");
            default -> System.out.println("Invalid input");
        }*/
    }
}

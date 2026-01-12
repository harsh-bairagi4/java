package harsh;

import java.util.Scanner;

public class Nestesd_Enhanced_One {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        int empID = in.nextInt();
        switch (empID) {
            case 1 -> System.out.println("Harsh Bairagi");
            case 2 -> System.out.println("Ansh Patel");
            case 3 -> System.out.println("Shubham Jangid");
            case 4 -> {
                System.out.println("Enter the department");
                String department = in.next();
                switch (department) {
                    case "it":
                        System.out.println("IT Department");
                        break;
                    case "Management":
                        System.out.println("Management Department");
                        break;
                    default:
                        System.out.println("No Department Entered");

                }
            }
            default -> System.out.println("Enter correct data ");
        }

        }
    }



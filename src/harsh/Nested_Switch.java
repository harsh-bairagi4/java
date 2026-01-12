package harsh;

import java.util.Scanner;

public class Nested_Switch {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        int empID = in.nextInt();
        switch (empID){
                case 1:
                System.out.println("Harsh Bairagi");
                break;
                case 2:
                System.out.println("Ansh Patel");
                break;
                case 3:
                System.out.println("Shubham Jangid");
                break;
                case 4:
                    System.out.println("Enter the department");
                    String department  = in.next();
                    switch (department){
                        case "it":
                            System.out.println("IT Department");
                            break;
                        case "Management":
                            System.out.println("Management Department");
                            break;
                        default:
                            System.out.println("No Department Entered");

                    }
                break;
            default:
                System.out.println("Enter correct data ");
        }

    }
}

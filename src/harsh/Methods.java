package harsh;

import java.util.Scanner;

public class Methods {
    public static void main(String[] args) {
        sum();
        int ans = sub(4,2);
        System.out.println(ans);
    }
        static void sum() {
            Scanner in = new Scanner(System.in);
            System.out.println("Enter the num_1");
            int num_1 = in.nextInt();
            System.out.println("Enter the num_2");
            int num_2 = in.nextInt();
            int result = num_1 + num_2;
            System.out.println(result);
            // Now instead of writing the whole above thing , we can make a function of it.
        }
        static int sub(int a,int b){
        int result = a - b;
        return result;
        // Return statement says that function is over
//            System.out.println("This will never execute");
        }

}

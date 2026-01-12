package harsh;

import java.util.Arrays;
import java.util.Scanner;

public class Input_arr {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        array of primitives
        int[] arr = new int[5];
//        arr[0] = 23;
//        arr[1] = 34;
//        arr[2] = 45;
//        arr[3] = 12;
//        arr[4] = 19;
//        // internally it has stored above thing as:
//        // [23, 34, 45, 12, 19]
//        System.out.println(arr[3]);
//        // input using for loops;
        for (int i= 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
//        // Enhanced way of printing
        for (int num : arr){ // for every element in array, print the element.
            System.out.print(num + " "); // here num represents elements of the array
        }

        // array of objects
        String[] arr1 = new String[4];
        for (int i=0; i<arr1.length; i++){
            arr1[i] = in.next();
            System.out.print(arr1[i] + " ");
        }
        // modify
        arr1[1] = in.next();
        System.out.println(arr1[1] +" "+ arr1[2] );
        System.out.println(Arrays.toString(arr1));
    }
}

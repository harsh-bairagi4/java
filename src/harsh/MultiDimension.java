package harsh;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimension {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        /*
            1  2  3
            4  5  6
            7  8  9
         */

      //  int[][] arr = new int[3][3];// Adding no. of columns in 2-D array is not mandotary
        int[][] arr_1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        //The array can be like this also.
        int[][] arr2D = {
                {1, 2, 3}, //0th index
                {4, 5, }, //1st index
                {6, 7, 8, 9} //2nd index --> arr2D[2] = {6, 7, 8, 9}
        };

        int[][] arr= new int[3][3];
        System.out.println(arr.length);// no. of  rows
        //input
        for (int row = 0; row < arr.length;row++){
            // for each column in every row
            for (int col = 0; col<arr[row].length; col++) {
                arr[row][col] = in.nextInt();
            }
        }
        //output
      /*  for (int row = 0; row < arr.length;row++){
            System.out.print("[");
            // for each column in every row
            for (int col = 0; col<arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.print("]");
            System.out.println();
            }
        System.out.println();
        // using array.tostring
        for (int row = 0; row < arr.length;row++) {
            System.out.println(Arrays.toString(arr[row]));
        }*/

        // Enhanced for loop
        for(int[] a : arr) {
            System.out.println(Arrays.toString(a));
        }
        //same thing with string data type
        /*String[] arrr = new String[4];

        for (String element : arrr){
            System.out.println(element);
        }*/
    }
}

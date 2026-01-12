package harsh;

import java.util.Arrays;

public class Reverse_Array {
    public static void main(String[] args) {
        int[] arr= {1, 3, 23, 8, 14};
        int[] arr_1= { 2, 33, 54, 23, 233, 88};
        reverse(arr_1);
        System.out.println(Arrays.toString(arr_1));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length-1;

        while (start < end){
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    static void swap(int[] arr, int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}

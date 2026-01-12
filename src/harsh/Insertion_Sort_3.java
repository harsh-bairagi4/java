import java.util.Arrays;

public class Insertion_Sort_3 {
    public static void main(String[] args) {
        int[] arr = {5, 3, 4, 1, 2};
        int[] arr_1 = { -3, 3, -6, 2, 0, 1, -65};
        insertion(arr);
        insertion(arr_1);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr_1));
    }
    static void insertion(int[] arr){
        for ( int i = 0; i< arr.length-1; i++ ){
            for (int j = i+1; j > 0; j--){
                if (arr[j] < arr[j-1]){
                    swap(arr, j, j-1);
                }
                else {
                    break;
                }
            }
        }
    }
    static void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}

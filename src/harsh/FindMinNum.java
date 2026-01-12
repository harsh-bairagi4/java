package harsh;

public class FindMinNum {
    public static void main(String[] args) {
        int[] arr= {88, 22, 44, 1, 67, 23, 24};
        System.out.println(min(arr));
    }
    //assume arr.length != 0
    static int min (int[] arr) {
        int min = arr[0];
        for (int i=1; i< arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
}

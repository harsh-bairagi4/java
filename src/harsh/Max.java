package harsh;

public class Max {
    public static void main(String[] args) {
        int[] arr = {1, 3, 23, 9, 18,1,};
        System.out.println(max(arr));
        System.out.println(maxRange(arr, 2,5));
    }

    static int max(int[] arr) {
        int max = arr[0];
        for (int i=0; i< arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;

    }
    // if max value in range just write--->
    static int maxRange(int[] arr, int start, int end) {
        // work on edge cases here by yourself
        if(end < start){
            return -1;
        }

        if( arr== null){
            return -1;
        }
        //------------------

        int max = arr[start];
        for (int i= start; i< end; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;

    }
}


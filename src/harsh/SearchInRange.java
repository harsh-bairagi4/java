package harsh;

public class SearchInRange {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2 ,44, -55, -3, 6};
        int target = 44;
        int ans= linearSearch(arr, target,3,7);
        System.out.println(ans);
    }

    static int linearSearch (int[] arr, int target, int start, int end){
        if (arr.length == 0){
            return -1;
        }

        // run a for loop
        for (int index = start; index<= end; index++) {
            // check for element at every index if it is = target
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }
        return -1;
    }
}

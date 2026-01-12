package harsh;
// leetcode question

public class SmallestLetter_3 {
    public static void main(String[] args) {
        char[] arr = {'c' , 'f'  , 'j'};
        char target = 'd';
        char ans = nextGreatestLetter(arr, target);
        System.out.println(ans);
    }

    // return the index of smallest number >= target
    static char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            // find the middle element
            // int mid = (start + end) / 2; // might be possible that (start + end) exceeds the range of int in java;
            int mid = start + (end - start) / 2; // that's why we write it like this , because mathematically it means same;

            if (target < letters[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return letters[start % letters.length];
    }
}


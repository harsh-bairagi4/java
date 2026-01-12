package harsh;

public class Palindrome_17 {
    public static void main(String[] args) {
        String str = "abccba"; // even
        String str_1 = "abcdcba"; //odd
        String str_2 = "t"; //single
        String str_3 = null; //empty

        System.out.println(isPalindrome(str));
        System.out.println(isPalindrome(str_1));
        System.out.println(isPalindrome(str_2));
        System.out.println(isPalindrome(str_3));
    }
    static boolean isPalindrome(String str) {
        if (str == null || str.length() == 0){
            return true;
        }
        str = str.toLowerCase();
        for(int i = 0; i < str.length() / 2; i++) {
            char start = str.charAt(i);
            char end = str.charAt(str.length() - 1 - i);

            if (start != end) {
                return  false;
            }
        }
        return true;
    }
}

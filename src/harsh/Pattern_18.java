package harsh;

import static java.lang.Math.min;

public class Pattern_18 {
    public static void main(String[] args) {
        System.out.println("1st: ");
        pattern(4);
        System.out.println();
        System.out.println("2nd: ");
        pattern_1(5);
        System.out.println();
        System.out.println("3rd: ");
        pattern_3(5);
        System.out.println();
        System.out.println("4th: ");
        pattern_4(5);
        System.out.println();
        System.out.println("5th: ");
        pattern_5(4);
        System.out.println("6th: ");
        pattern_6(5);
        System.out.println();
        System.out.println("7th: ");
        pattern_7(5);
        System.out.println();
        System.out.println("8th: ");
        pattern_8(8);
        System.out.println();
        System.out.println("9th: ");
        pattern_9(5);
        System.out.println();
        System.out.println("10th: ");
        pattern_10(4);
        System.out.println();
        System.out.println("11th: ");
        pattern_11(4);
        System.out.println();
        System.out.println("12th: ");
        pattern_12(4);
        System.out.println();
        System.out.println("13th: ");
        pattern_13(4);
    }
    static void pattern(int n){
        for (int row = 1; row <= n; row++) {

            // for every row, run the col
            for (int col = 1; col <= row; col++){
                System.out.print("*");
            }

            // when one row is printed , we need to add a newline
            System.out.println();
        }
    }
    static void pattern_1(int n){
        for (int row = 1; row <= n; row++){
            for (int col = 1;  col<=5; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern_3(int n){
        for (int row = 1; row <= n; row++){
            for (int col = 5; col >= row; col--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern_4(int n){
        for (int row = 1; row <= n; row++) {

            // for every row, run the col
            for (int col = 1; col <= row; col++){
                System.out.print(col + " ");
            }

            // when one row is printed , we need to add a newline
            System.out.println();
        }
    }
    static void pattern_5(int n){
        for (int row = 0; row < 2 * n; row++){
            int totalColsInRow = row > n ? 2 * n - row - 1 : row;
            for (int col = 0; col < totalColsInRow; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern_6(int n){
        for (int row = 1; row < 2 * n; row++){
            int totalColsInRow = row > n ? 2 * n - row  : row;
            for (int col = 1; col <= totalColsInRow; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern_7(int n){
        for (int row= 0; row < 2*n ; row++){
            int totalColsInRow = row > n ? 2 * n -row : row;
            int spaces = n - totalColsInRow;
            for (int i = 0; i < spaces ; i++) {
                System.out.print(" ");
            }
            for (int col = 0; col < totalColsInRow; col++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    static void pattern_8(int n){
        for (int row= 0; row < n ; row++){
            if (row == 0 || row == n - 1){
                for (int col = 0; col < n; col++){
                    System.out.print("*");
                }
            }
            else {
                System.out.print("*");
                int spaces = n -2;
                for (int i = 0; i< spaces; i++ ){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern_9(int n){
        for (int row = 1; row <= n; row++){
            for (int spaces= 0; spaces < n- row; spaces++){
                System.out.print(" ");
            }
            for (int col = row; col >= 1; col--){
                System.out.print(col);
            }
            for (int col= 2; col <= row; col++){
                System.out.print(col);
            }
            System.out.println();
        }
    }
    static void pattern_10(int n){
        for (int row = 1; row < 2 * n ; row++){

            int c = row > n ? 2 * n -row : row;

            for (int spaces= 0; spaces < n- c; spaces++){
                System.out.print("  ");
            }
            for (int col = c; col >= 1; col--){
                System.out.print(col + " ");
            }
            for (int col= 2; col <= c; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
    static void pattern_11(int n){
        n = 2 * n;
        for (int row = 0; row <=  n ; row++){
            for (int col = 0; col <=  n ; col++) {
                int left= col;
                int right = n - col;
                int up = row;
                int down = n - row;
                int one= min(left, right);
                int two = min(up, down);
                int atEveryIndex = min(one, two);
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }
    static void pattern_12(int n) {
        n = 2 * n;
        for (int row = 0; row <= n; row++) {
            for (int col = 0; col <= n; col++) {
                int atEveryIndex = Math.min(Math.min(row, col), Math.min(n - row, n - col));
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }
    static void pattern_13(int n) {
        int originalN = n;
        n = 2 * n;
        for (int row = 0; row <= n; row++) {
            for (int col = 0; col <= n; col++) {
                int atEveryIndex = originalN - Math.min(Math.min(row, col), Math.min(n - row, n - col));
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }
}

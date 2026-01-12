package harsh;

public class CountNums {
    public static void main(String[] args) {
        int n = 12373933;
        int count = 0;
        while (n>0) {
            int result = n % 10;
            if (result == 3) {
                count++;
            }
            n = n / 10;
        }
                System.out.println(count);

    }
}

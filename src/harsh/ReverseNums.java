package harsh;

public class ReverseNums{
    public static void main(String[] args) {
        int num = 123456789;
        int result = 0;
        while (num>0){
            result = num % 10;
            num = num /10;
            System.out.print(result);
        }

    }
}

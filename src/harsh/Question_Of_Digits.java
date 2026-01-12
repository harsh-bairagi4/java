package harsh;
public class Question_Of_Digits{
    public static void main(String[] args){
        int[] arr = {18, 124, 9, 1764, 98, 1, -12, -14};
        int result= findnumbers(arr);
        System.out.println(result);
    }
    static int findnumbers(int[] arr){
        int count = 0;
        for(int element : arr){
            if(even(element)){
                count++;
            }
        }
        return count;
    }

    static boolean even(int element){
        int number = digit(element);
        if(number % 2 == 0){
            return true;
        }
        return false;
    }

    static int digit(int element){
        if(element < 0){
            element = element * -1;
        }
        if(element == 0){
            return 1;
        }
        int count = 0;
        while(element > 0){
            count++;
            element /= 10;
        }
        return count;
    }
}
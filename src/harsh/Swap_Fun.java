package harsh;
public class Swap_Fun{
    public static void main(String[] args){
        String name = "Rahul";
        swap(name);
        System.out.println(name);

        int a = 10;
        int b = 20;
        swap2(a, b);
        System.out.println(a + " " + b);

    }
    static void swap(String name){
        name = "Adarsh";
    }
    static void swap2(int a , int b){
        int temp = a;
        a = b;
        b = temp;
    }
}
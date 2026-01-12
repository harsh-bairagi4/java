package harsh;
// Function having same name ,but different parameter is known as function overloading.


import java.util.Arrays;

public class Function_Overloading {
    public static void main(String[] args) {
        fun(3);
        fun("Harsh", "Ansh");
        int ans_2 =sum(6 ,66, 53);
        int ans_1 =sum(7,77,88);
        int ans = sum(6, 61);
        System.out.println(ans);
        System.out.println(ans_1);
        System.out.println(ans_2);
        demo(3, 32,42 );
        demo("Harsh", "Bairagi" , "Ansh" , "Shyam");

    }
    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void demo(String ...v) {
        System.out.println(Arrays.toString(v));
    }
    static int sum(int a, int b) {
        return a + b;
    }

    static int sum(int a, int b, int c) {
        return a + b +c;
    }
    static void fun(int a) {
        System.out.println(a);
    }
    static void fun(String name ,String naam) {
        System.out.println(name +" "+ naam);
    }
}

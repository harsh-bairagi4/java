package harsh;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun();
   fun(2,3,2,4,1,24,3);
   fun_1("Gourav", "Vijay", "Harsh" );
   multiple(32 , 23 , "harsh" , "ansh" , "shubham");
    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void fun_1(String ...v){
        System.out.println(Arrays.toString(v));
    }
    // In the below case the string should be at the last , you can't put it in between and interger at the last ,if you do so how the compiler would know when  the last int is coming;
    static void multiple (int a, int b, String ...v) {
    }
}

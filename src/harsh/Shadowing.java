package harsh;

public class Shadowing {
    // x will be available to everywhere which are initialised in the block of x;
    // used static to connect it with the main function'

    static int x = 22;
    public static void main(String[] args) {
        System.out.println(x); // it will print, 22
        int x = 49;// the class variable at line 7 is shadowed by this;
        System.out.println(x);// it will print, 49
        fun();
        int y;
       // System.out.println(y);// scope will begin when the value is initialised ;
        y= 31;
        int z;
    }
    static void fun(){
        System.out.println(x);
    }
}

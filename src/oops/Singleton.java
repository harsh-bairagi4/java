package oops;

public class Singleton {
    public static void main(String[] args) {
        Singleton2 obj = Singleton2.getInstance();
        Singleton2 obj2 = Singleton2.getInstance();
        Singleton2 obj3 = Singleton2.getInstance();

        // All above 3 ref variables are pointing to just one object
    }
}

 class Singleton2{
    private static Singleton2 instance;
    public static Singleton2 getInstance(){
        // check whether 1 obj only is created or not
        if (instance == null){
            instance = new Singleton2();
        }
        return instance;
    }
}

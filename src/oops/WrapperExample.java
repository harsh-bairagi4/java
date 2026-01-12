package oops;

public class WrapperExample {
    public static void main(String[] args) {
        int a = 45;
        int b = 32;
        Integer num = 45; // This will create the object
        final Integer num2 = 23;

        System.out.println(num.compareTo(a));

        swap(a, b);
        System.out.println(a + " " + b);

        swap(num, num2);
        System.out.println(a + " " + b);

        final int BONUS = 2;
        final A harsh = new A("Harsh Bairagi");
        System.out.println(harsh.name);
        harsh.name = "other name";
        System.out.println(harsh.name);

    }
    static void swap(int a , int b){
        int temp = a;
        a = b;
        b = temp;
    }
    static void swap (Integer a, Integer b){
        int temp = a;
        a = b;
        b = temp;
    }
}
class A {
    String name;
    public A(String name){
        this.name = name;
    }
}

package harsh;

public class Scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        //You cannot access "marks" here as it is in function;
       //System.out.println(marks);
    }
    // so this was our function scooping;
    static void random (int marks){
        int num = 67;
        //You cannot access "a" here in function;
        //System.out.println(a);
        System.out.println(num);
        System.out.println(marks);
    }
}

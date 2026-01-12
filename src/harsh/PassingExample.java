package harsh;

public class PassingExample {
    public static void main(String[] args) {
        String name ="Harsh Bairagi";
        greet(name);
        //This thing can't be done, because naam variable cannot be defined outside the function;
        //System.out.println(naam);
    }
    static void greet(String naam){
        System.out.println(naam);
    }
}

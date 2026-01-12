package harsh;

public class Arguments {
    public static void main(String[] args) {
//        int ans = sum3(20 , 30);
//        System.out.println(ans);
        String personlised = myGreet("Harsh");
        System.out.println(personlised);
    }

    // YOU CAN MAKE THE FUNCTION DIRECTLY BY ALT + ENTER ON THE FUNCTION NAME IN MAIN FUNCTION;
    static String myGreet(String name) {
        String message = "Hello " + name;
        return message;
    }



    // Same thing we can do with string
  /*  static int sum3(int a , int b){
        int sum = a + b;
        return sum;
    }*/

}

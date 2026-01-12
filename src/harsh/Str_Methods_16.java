import java.util.Arrays;

public class Str_Methods_16 {
    public static void main(String[] args) {
        String name = "Kunal Kushwaha Harsh Bairagi";
        System.out.println(Arrays.toString(name.toCharArray()));

        //Below one will not change the original one
        System.out.println(name.toLowerCase());

        System.out.println(name);

        System.out.println(name.indexOf('a'));

        System.out.println("    Harsh   ".strip());

        //This one will basically dividing the elements in the space wherever the space is
        System.out.println(Arrays.toString(name.split(" ")));
    }
}


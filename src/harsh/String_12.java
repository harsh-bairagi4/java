package harsh;

public class String_12 {
    public static void main(String[] args) {

        // It gives true because both the objects are created in string pool and both the variables are pointing to the same object
        String a = "Kunal";
        String b = "Kunal";
        System.out.println(a==b);

        // It gives false because we have created different objects explicitally
        String name1 = new String("Kunal");
        String name2 = new String("Kunal");
        System.out.println(name1 == name2);

        // It will also give true
        String c = a;
        System.out.println(c == a);

        //What if we only want to check the values
        System.out.println(name1.equals(name2));

        //What if we change the values
        String name3 = new String("Kunal");
        String name4 = new String("Kunal   ");
        System.out.println(name3.equals(name4));

        //Method for finding character in a string
        System.out.println(name3.charAt(0));
    }
}

package harsh;

public class Blockscooping {
    public static void main(String[] args) {
        int a = 19;
        int b = 34;
        // We have created a new block below

        {
            //int a = 43;
            // The above line is showing error because it is initialised above in the same method;
            // but we can modify it
            a = 32;

            int c = 32;
            //Values initialised in this block , will remain in block
        }
        System.out.println(a);
        // scooping in for loops
        for (int i= 0; i < 4; i++){
            System.out.println(i);
        }

//        you cannot use it outside the for loop block
//        System.out.println(i);
    }
}

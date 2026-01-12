package harsh;

public class Arrays {
    public static void main(String[] args) {
        // syntax
        // datatype[] variable_name = new datatype[size];
        // store 5 roll numbers:

        int[] roll_no = new int[5];

        //or directly
        int[] roll_no2 = {23, 32, 2, 22, 23};

        int[] ros; // declaration of array. ros is getting defined in the stack
        ros = new int [5]; //actually here object is being created in the memory (heap)
        System.out.println(ros[1]);

        String[] arr= new String[4];
        System.out.println(arr[0]);
    }
}

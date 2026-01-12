package harsh;
import java.util.Scanner;

public class Random {
    public static void main(String[] args)
    {
        String str, word ,word1;
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the String: ");
        str = scan.nextLine();
        System.out.print("Enter the Word to Remove: ");
        word1 = scan.nextLine();
        System.out.print("Enter the second Word to Remove: ");
        word = scan.nextLine();

        str = str.replaceAll(word, "");
        str = str.replaceAll(word1, "");

        System.out.println("\nThe new string is: " +str);
    }
}
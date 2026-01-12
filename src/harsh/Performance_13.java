package harsh;

public class Performance_13 {
    public static void main(String[] args) {
        for (int i = 0; i < 26; i++) {
            char ch =  (char)('a' + i);
            System.out.print(ch + " ");
        }
        System.out.println();

        //In string case
        String series = "";
        for (int i = 0; i < 26; i++) {
            char ch =  (char)('a' + i);
           series = series + ch; // series += ch
        }
        System.out.println(series);
    }
}

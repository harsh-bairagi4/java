package harsh;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        //Syntax
        ArrayList<Integer> list = new ArrayList<>(10);

       /* list.add(67);
        list.add(22);
        list.add(11);
        list.add(44);
        list.add(532);
        list.add(523);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(67);
        list.add(222);
        list.add(223);
        list.add(226);
        list.add(227);
        list.add(2299);*/

      /*  System.out.println(list.contains(222));
        System.out.println(list.contains(22212));

        System.out.println(list);
        list.set(0, 99);
        System.out.println(list);
        list.remove(2);
        System.out.println(list);
*/
        //input
        for(int i= 0; i < 5; i++) {
            list.add(in.nextInt());
        }

        //get item at any index
        for (int i = 0; i < 5; i++) {
            System.out.println(list.get(i)); //pass index here, list[index]  syntax will not work here;
        }

 //       System.out.println(list);
    }
}

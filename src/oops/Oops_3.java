package oops;

public class Oops_3 {
    public static void main(String[] args){
//        Box box = new Box(4, 5, 6);
//        Box another = new Box(box);
//        System.out.println(box.length + " " + box.width + " " + box.height);
//        System.out.println(another.length + " " + another.width + " " + another.height);
//        Box first = new BoxWeight();
//        System.out.println(first.height);
//        System.out.println(first.width);
//        System.out.println(first.weight);


        BoxWeight box3 = new BoxWeight();
        System.out.println(box3.weight + " " + box3.height);

        BoxWeight box4 = new BoxWeight(3.2, 5.2, 2.2, 3);
        System.out.println(box4.weight + " " + box4.height);

        BoxPrice box5 = new BoxPrice();
        System.out.println(box5.cost);
        System.out.println(box5.weight);
        System.out.println(box5.height);

        BoxPrice box6 = new BoxPrice(2.2, 4.2, 2.3, 4.3, 5.5);
        System.out.println(box6.width);
        System.out.println(box6.height);
        System.out.println(box6.cost);
        System.out.println(box6.weight);

        BoxWeight box7 = new BoxPrice(box6);
        System.out.println(box7.width);
        System.out.println(box7.height);
//        System.out.println(box7.cost);
        System.out.println(box7.weight);
    }
}
 class Box{
    private double length;
    double height;
    double width;
    Box(){
        this.length = -1;
        this.height = -1;
        this.width = -1;
    }


    Box(double side){
        this.length = side;
        this.height = side;
        this.width = side;
    }
    Box(double l, double h, double w){
        this.length = l;
        this.height = h;
        this.width = w;
    }
    Box(Box box){
        this.length = box.length;
        this.width = box.width;
        this.height = box.height;
    }
    public void information(){
        System.out.println("Running the box");
    }
}

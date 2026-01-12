package oops;

public class Main {
    public static void main(String[] args) {
        Shapes shape = new Shapes();
        Circle circle = new Circle();
        Shapes square = new Squares();
        square.area();
        circle.area();
        shape.area();
    }
}

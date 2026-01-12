package oops;

public class ObjectPrint{
    int num;
    public ObjectPrint(int num){
        this.num = num;
    }
    public String toString(){
        return "ObjectPrint{" +
                "num=" + num +
                '}';
    }
    public static void main(String[] args) {
        ObjectPrint obj = new ObjectPrint(3);
        ObjectPrint obj2 = new ObjectPrint(5);
        System.out.println(obj);
        System.out.println(obj2);
    }
}

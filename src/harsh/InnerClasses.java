package harsh;

public class InnerClasses {
    static class Test{
        String name;
        public Test(String name){
            this.name = name;
        }

        @Override
        public String toString(){
            return name;
        }
    }
    public static void main(String[] args) {
        Test obj = new Test("Ram");
        Test obj2 = new Test("Rahul");

        System.out.println(obj.name);
        System.out.println(obj);
        System.out.println(obj2.name);
    }
}

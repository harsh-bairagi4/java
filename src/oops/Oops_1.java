package oops;

public class Oops_1 {
    public static void main(String[] args){

        Student harsh= new Student();
        System.out.println(harsh);
        harsh.greeting();
        harsh.changeName("Ram");

        System.out.println(harsh.rno);
        System.out.println(harsh.name);
        System.out.println(harsh.marks);

        harsh.greeting();
        harsh.rno = 22;
        harsh.name = "Harsh Bairagi";
        harsh.marks = 6.9f;

        System.out.println(harsh.rno);
        System.out.println(harsh.name);
        System.out.println(harsh.marks);

        Student rahul = new Student(23, "Rahul", 43.3f);

        System.out.println(rahul.rno);
        System.out.println(rahul.name);
        System.out.println(rahul.marks);

        Student random = new Student(rahul);
        System.out.println(random.name);
        System.out.println(random.marks);

        Student one = new Student();
        Student two = one;

        one.name = "Something something";
        System.out.println(two.name);

    }
}
class Student{
    int rno;
    String name;
    float marks = 33f;

    void greeting(){
        System.out.println("Hello! My name is " + this.name);
    }
    void changeName(String name){
        this.name = name;
    }

    Student(){
        this.rno = 13;
        this.name = "Harsh Bairagi";
        this.marks = 88.5f;
    }
    Student(int rno, String name, float marks){
       this.rno = rno;
        this.name = name;
        this.marks = marks;
    }
    Student (Student other){
        this.rno = other.rno;
        this.name = other.name;
        this.marks = other.marks;
    }

}

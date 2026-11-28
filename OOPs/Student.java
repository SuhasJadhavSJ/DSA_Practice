package OOPs;

/**
 * Student
 */
public class Student {

    String name;
    int rollNo;
    double marks;

    void setDetails(String name, int rollNo, double marks){
        this.marks = marks;
        this.name = name;
        this.rollNo = rollNo;
    }

    void display(){
        System.out.println("Name :"+ name);
        System.out.println("RollNo. :" + rollNo);
        System.out.println("Marks :"+ marks);
    }
}
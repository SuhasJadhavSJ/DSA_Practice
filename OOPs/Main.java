package OOPs;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.setDetails("Suhas",65,82.80);
        s1.display();
        s1.name = "Rahul";
        s1.display();
        s2.setDetails("Jadhav",66,90.80);
        s2.display();
    }
}
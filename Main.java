public class Main{

    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student();

        
        student1.name = "John";
        student1.age = 34;
        student1.course = "ADSE";

        student2.name = "James";
        student2.age = 24;
        student2.course = "ACNS";

        student1.display();
        System.out.println("\n");
        student2.display();
        // System.out.println(student1.age);
        // System.out.println(student1.course);
    }
}
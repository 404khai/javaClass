public class Employee {
    String name;
    double salary;

    void work(){
        System.out.println(name + " is working");
    }

    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
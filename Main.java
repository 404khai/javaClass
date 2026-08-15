public class Main{

    public static void main(String[] args) {

        // Payment payment = new Payment();
        
        var card = new CardPayment(5000);
        card.makePayment();
        card.showAmount();

        var transfer = new BankTransfer(5000);
        transfer.makePayment();
        transfer.showAmount();
        
        // DOG OBJECT
        // Dog dog = new Dog();
        // dog.makeSound();

        // // SOFTWARE ENGINEER SUB CLASS
        // SoftwareEngineer engineer = new SoftwareEngineer();
        // engineer.name = "David";
        // engineer.salary = 500000;
        // engineer.programmingLanguage = "Java";

        // engineer.work();
        // System.out.println("Employee Info \n");
        
        // engineer.displayInfo();
        // engineer.writeCode();

        // System.out.println();

        // // PRODUCT MANAGER SUB CLASS
        // ProductManager manager = new ProductManager();
        // manager.name = "Joy";
        // manager.salary = 300000;
        // manager.product = "Internal Tools";

        // manager.work();
        // manager.displayInfo();
        // manager.manageProduct();
        // System.out.println();
        
       
       
       
       
        
        
        // Person person1 = new Person();
        // person1.introduce();
        
        // CREATES AN OBJECT OF STUDENT CLASS
        // Student student1 = new Student();

        // CALLING THE SETTER TO MODIFY / UPDATE THE AGE EXTERNALLY
        // student1.setAge(-15);
        // CALLING THE GETTER TO GET THE AGE
        // System.out.println(student1.getAge());

        
        // AN OBJECT CREATED PASSING VALUES REQUIRED FROM THE PARAMETERS
        // Student student1 = new Student("Jude", 20, "ADSE");  
        
        // MANUALLY DECLARING THE VALUES FOR THE VARIABLES NEEDED BY THE STUDENT CLASS TO CREATE STUDENT1 OBJECT
        // Student student1 = new Student();
        // student1.name = "John";
        // student1.age = 34;
        // student1.course = "ADSE";

        // CALLING THE DISPLAY FUNCTION
        // student1.display();
        // System.out.println("\n");
        
        // System.out.println(student1.name);
        // System.out.println(student1.course);

        // Student student1 = new Student();
    

        // student1.setAge(20);
        // System.out.println(student1.getAge());


        // CONSTRUCTOR OVERLOADING
        // Student s1 = new Student();
        // Student s2 = new Student("gerald");
        // Student s3 = new Student("jesse", 13);
        
        // System.out.println(s1.name);
        // System.out.println(s3.age);
        // System.out.println(student2.name);
    
    }
}
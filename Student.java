public class Student{
    // ENCAPSULATION MAKING FIELDS PRIVATE TO HIDE DATA
    private String name;
    private int age;
    private String course;

    // GETTER METHOD
    public int getAge(){
        return age;
    }

    // SETTER METHOD WITH AN AGE VALIDATION i.e no negative number less than 0 can be set as age
    public void setAge(int age){
        if(age >= 0){
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }

    // CONSTRUCTOR OVERLOADING: MULTIPLE CONSTRUCTORS, DIFFERENT PARAMETERS LISTS / ARGUMENTS
    // A CONSTRUCTOR a special block of code similar to a method that is automatically called when a new object of a class is created
    // Student(){
        
    // }
    
    // Student(String name, int age){
    //     this.name = name;
    //     this.age = age;
    // } 

    // Student(String name){
    //     this.name = name;
    // }

    // Student(){
    //     name = "Daniel";
    //     age = 12;
    //     course = "ADSE";
    // }

    

    // CONSTRUCTOR WITH PARAMETERS
    // Student(String studentName, int studentAge, String studentCourse){
    //     name = studentName;
    //     age = studentAge;
    //     course = studentCourse;
    // }


    
    // DISPLAY METHOD
    // void display(){
    //     System.out.println("Name: " + name);
    //     System.out.println("Age: " + age);
    //     System.out.println("Course: " + course);
    // }
}
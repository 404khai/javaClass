public class Dog extends Animal{

    // OVERRIDING MAKE SOUND FROM ANIMAL
	@Override
	void makeSound(){
	    // Get the original makeSound method using super
	    super.makeSound();
	    System.out.println("Dog barks");
	}
}
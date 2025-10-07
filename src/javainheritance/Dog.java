package javainheritance;

public class Dog extends Animal{
	void bark() {
		System.out.println("The dog barks.");
	}
	
	String name = "Dog";
	Dog() {
		super();
		System.out.println("Dog Constructor.");
	}
	void showName() {
		super.showName();
		System.out.println("Child Name: " + name);
	}
}

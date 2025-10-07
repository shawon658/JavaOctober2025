package javainheritance;

public class Animal {

	void eat() {
		System.out.println("This Animal eats food.");
	}
	
	String name = "Animal";
	Animal() {
		System.out.println("Animal Constructor.");
	}
	void showName() {
		System.out.println("Name: "+ name);
		
	}

}

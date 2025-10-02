package methods;

public class AllMethods {

	public static void main(String[] args) {
		
		System.out.println("===== STATIC METHODS =====");
		
		showStatic();
		
		System.out.println("Multiplication: "+ multiply(5,10));
		System.out.println("Static variable: "+ staticVar);
		
		 System.out.println("\n===== NON-STATIC METHODS =====");
		 
		 AllMethods obj = new AllMethods();
		 
		 obj.sayHello();
		 obj.greet("shawon");
		 System.out.println("Returned number: " + obj.getNumber());
		 System.out.println("sum of two numbers: " + obj.add(10, 20));
		 System.out.println("Sum of three numbers: " + obj.add(5, 10, 20));
		 System.out.println("Sum of double numbers: " + obj.add(2.5,3.5 ));
		 System.out.println("Instance Variable: " + obj.instanceVar);
		 
	}
	 // Instance and Static Variables
		private int instanceVar = 50;
		private static String staticVar = "I am shawon!";
		
	public AllMethods(){
		System.out.print("Constructor called: Object created.\n");
		
	}
	
	  // -------------------------
    // Non-Static Methods
    // -------------------------
	
	 // No parameters, no return
	
	public void sayHello() {
		System.out.println("Hello! ((Non-static, no parameters)");
		
	}
	

    // With parameter, no return
	
	public void greet(String name) {
		System.out.print("name" + name + "! \"! (Non-static, with parameter)");
		
	}
	
	// No parameter, with return
	
	public int getNumber() {
		return 100;
	}
	
	// With parameters, with return
	
	public int add(int a, int b) {
		return a + b;
	}
	
	 // Method Overloading
	
	public int add (int a, int b, int c) {
		return a * b + c;
	}
	public double add(double a, double b) {
		return a + b;
	}
	
	// -------------------------
    // Static Methods
    // -------------------------
	
	// No parameters, no return
	
	public static void showStatic() {
		System.out.println("Static method called (no parameters)");
		
	}
	
	  // With parameters, with return
	
	public static int multiply(int a, int b) {
		return a * b;
	}
	
	
	
	
	
	
}

package dataTypeDemo;

public class DataTypesDemo {
	
	 // Instance variables
    int instanceNumber = 42;       // primitive
    String instanceText = "Hello"; // non-primitive
    

    // Static variable
    static double staticValue = 3.14159;
    
    
    /*Here is all example of Primivtive and non primitive data type.
    ✅ Primitive Data Types

    The basic, predefined types in Java (8 total) that store simple values directly in memory.

    ✅ Non-Primitive Data Types

    Reference types created by Java or programmers that store the memory address of objects rather than the value itself.*/
    
    public void showDataTypes() {
        System.out.println("===== JAVA DATA TYPES DEMO =====");

        // ===== 1. PRIMITIVE DATA TYPES =====
        byte b = 127;             // 8-bit, range -128 to 127
        short s = 32000;          // 16-bit, range -32,768 to 32,767
        int i = 100000;           // 32-bit
        long l = 123456789L;      // 64-bit (note the 'L')
        float f = 5.75f;          // 32-bit decimal (note the 'f')
        double d = 19.99;         // 64-bit decimal
        char c = 'A';             // single character, uses single quotes
        boolean flag = true;      // true or false

        System.out.println("\n--- Primitive Data Types ---");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + flag);
        
     // ===== 2. NON-PRIMITIVE (REFERENCE) DATA TYPES =====
        
        String str = "Java is powerful!"; // String is aclass, not primitive
        int[] numbers = {1,2,3,4,5}; //Array
        DataTypesDemo obj = new DataTypesDemo(); //Object of calss
        
        System.out.println("\n----Non-Primitive Data Types---");
        System.out.println("String"+ str);
        System.out.println("Array element [0]: " + numbers[0]);
        System.out.println("Object Instance Variables: " + obj.instanceText);
        
        // ===== 3. STATIC & INSTANCE USAGE =====
        System.out.println("\n--- Static & Instance Variables ---");
        System.out.println("Instance Number: " + instanceNumber);
        System.out.println("Static Value: " + staticValue);

        // ===== 4. TYPE CASTING =====
        //The process of converting a variable from one data type to another (either automatic widening or manual narrowing).
        
        System.out.println("\n--- Type Casting ---");
        int small = 10;
        double widen = small;        // Widening (automatic)
        double decimal = 9.78;
        int narrow = (int) decimal;  // Narrowing (manual)

        System.out.println("Widening (int -> double): " + widen);
        System.out.println("Narrowing (double -> int): " + narrow);
        
    }     
	
	//Main method

	public static void main(String[] args) {
		DataTypesDemo obj = new DataTypesDemo();
		obj.showDataTypes();

	}

}

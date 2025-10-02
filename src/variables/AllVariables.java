package variables;

public class AllVariables {

    // ------------------------------
    // Instance (Global) Variable
    // ------------------------------
    int instanceVariable = 100;   // belongs to object, default = 0 if not initialized

    // ------------------------------
    // Static Variable
    // ------------------------------
    static String staticVar = "I am Shawon."; // belongs to class, shared by all objects

    // ------------------------------
    // Final Variable (Constant)
    // ------------------------------
    final double PI = 3.14159;   // cannot be changed once assigned

    // ------------------------------
    // Demonstration Method
    // ------------------------------
    public void showVariable() {
        // Local variables (must be initialized before use)
        byte b = 10;
        short s = 200;
        int i = 1000;
        long l = 10000000L;
        float f = 5.75f;
        double d = 19.99;
        char c = 'A';
        boolean flag = true;
        String str = "Hello Java!";

        // Printing Local Variables
        System.out.println("===== LOCAL VARIABLES =====");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + flag);
        System.out.println("String: " + str);

        // Printing Instance Variable
        System.out.println("\n===== INSTANCE VARIABLE =====");
        System.out.println("Instance Variable: " + instanceVariable);

        // Printing Static Variable
        System.out.println("\n===== STATIC VARIABLE =====");
        System.out.println("Static Variable: " + staticVar);

        // Printing Final Variable
        System.out.println("\n===== FINAL VARIABLE =====");
        System.out.println("Final PI Value: " + PI);

        // Shadowing Example (local variable hides instance variable)
        int instanceVariable = 500; // shadows the global one
        System.out.println("\n===== VARIABLE SHADOWING =====");
        System.out.println("Local Shadowed Variable: " + instanceVariable);
        System.out.println("Real Instance Variable (via this): " + this.instanceVariable);

        // Type Casting Examples
        System.out.println("\n===== TYPE CASTING =====");
        int small = 10;          // smaller data type
        double big = small;      // Widening (int -> double, automatic)
        System.out.println("Widening: int 10 -> double " + big);

        double decimal = 9.78;   // bigger data type
        int whole = (int) decimal; // Narrowing (double -> int, manual)
        System.out.println("Narrowing: double 9.78 -> int " + whole);
    }

    // ------------------------------
    // Static Method (cannot access instance vars directly)
    // ------------------------------
    public static void showStaticExample() {
        System.out.println("\n===== STATIC METHOD =====");
        System.out.println("Static Variable: " + staticVar);
        // System.out.println(instanceVariable); // ERROR: needs object
    }

    // ------------------------------
    // Main Method
    // ------------------------------
    public static void main(String[] args) {
        System.out.println("Here are all the examples of Java Variables:\n");

        // Static access (no object needed)
        showStaticExample();

        // Object creation for non-static access
        AllVariables var = new AllVariables();
        var.showVariable();
    }
}

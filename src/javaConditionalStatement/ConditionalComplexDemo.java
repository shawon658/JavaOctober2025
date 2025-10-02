package javaConditionalStatement;

public class ConditionalComplexDemo {

	 public static void main(String[] args) {

	        System.out.println("===== COMPLEX JAVA CONDITIONALS DEMO =====");

	        // Example 1: Nested If with logical operators
	        int age = 22;
	        boolean hasTicket = true;
	        boolean isVIP = false;

	        System.out.println("\n--- 1. Nested If with logical operators ---");
	        if (age >= 18) {
	            if (hasTicket) {
	                if (isVIP) {
	                    System.out.println("Access granted to VIP lounge");
	                } else {
	                    System.out.println("Access granted to regular area");
	                }
	            } else {
	                System.out.println("Cannot enter: No ticket");
	            }
	        } else {
	            System.out.println("Cannot enter: Underage");
	        }

	        // Example 2: Complex If-Else If
	        int score = 78;
	        System.out.println("\n--- 2. Complex If-Else If ---");
	        if (score >= 90) {
	            System.out.println("Grade A");
	        } else if (score >= 75 && score < 90) {
	            System.out.println("Grade B");
	        } else if (score >= 50 && score < 75) {
	            System.out.println("Grade C");
	        } else {
	            System.out.println("Grade F");
	        }

	        // Example 3: Switch with String (Java 7+ feature)
	        String browser = "Chrome";
	        System.out.println("\n--- 3. Switch with String ---");
	        switch (browser) {
	            case "Chrome":
	            case "Edge":
	                System.out.println("Supported browser");
	                break;
	            case "Internet Explorer":
	                System.out.println("Unsupported browser");
	                break;
	            default:
	                System.out.println("Unknown browser");
	        }

	        // Example 4: Ternary Operator with Multiple Conditions
	        int x = 15, y = 20;
	        String result = (x > y) ? "X is bigger" 
	                       : (x == y) ? "X equals Y" 
	                       : "Y is bigger";
	        System.out.println("\n--- 4. Ternary Operator with Multiple Conditions ---");
	        System.out.println(result);

	        // Example 5: Nested If with combined logical operators
	        boolean isMember = true;
	        boolean hasCoupon = false;
	        double purchase = 1200.50;

	        System.out.println("\n--- 5. Discount Eligibility Example ---");
	        if ((isMember && purchase > 1000) || hasCoupon) {
	            System.out.println("Discount applied!");
	        } else {
	            System.out.println("No discount available");
	        }
	    }

}

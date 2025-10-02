package javaConditionalStatement;

public class ConditionalDemo {

	public static void main(String[] args) {
		
		System.out.println("===== JAVA CONDITIONAL STATEMENTS DEMO =====");
		
		int number = 25;
		
		//simple if
		System.out.println("\n--- 1. Simple if ---");
		if(number > 20) {
			System.out.println("Number is greater than 20");
			
		}
		
		// if else
		  System.out.println("\n--- 2. If-Else ---");
		  if (number % 2 == 0) {
			  System.out.println("Number is even.");
		  } else {
			  System.out.println("Number is odd.");
		  }
		  
		//  IF-ELSE IF-ELSE
		  if(number < 0) {
			  System.out.println("Nomber is Negative.");
		  } else if (number == 0){
			  System.out.println("Number is zero.");
		  } else {
			  System.out.println("Number is positive.");
		  }

	    // 4️NESTED IF
		  
		  if (number > 0) {
			  if (number < 50) {
				  System.out.println("Number is positive and less than 50.");
				  
			  }
		  }
		  

	   // 5️ SWITCH STATEMENT
		  
		  System.out.println("\n--- 5. Switch Statement ---");
		  
		  int day = 3;
		  switch(day) {
		  case 1:
			  System.out.println("Monday");
			  break;
		  case 2:
			  System.out.println("Tuesday");
			  break;
		  case 3:
			  System.out.println("Wednesday");
			  break;
		  case 4:
			  System.out.println("Thursday");
			  break;
		  case 5:
			  System.out.println("Friday");
			  break;
		  case 6:
			  System.out.println("Saturday");
			  break;
		  case 7:
			  System.out.println("Sunday");
			  default:
				  System.out.println("Invalid day");
			  
			  
		  }
		  
		  //Ternary Operator
		  
		  System.out.println("\n--- 6. Ternary Operator ---");
		  
		  int a = 10;
		  int b = 20;
		  String result = (a > b)? "a is greater" : "b is greater";
		  System.out.println(result);
		  
		   // 7️ MULTIPLE CONDITIONS USING LOGICAL OPERATORS  
		  System.out.println("\n--- 7. Multiple Conditions ---");
		  
		  int age = 25;
		  boolean hasID = true;
		  boolean hasPassport = false;
		  boolean hasVisa = true;
		  boolean isRaining = false;
		  
		  //&&
		  if(age >= 18 && hasID) {
			  System.out.println("Allowed to vote");
		  } else {
			  System.out.println("Not allowed to vote.");
		  }
		  
		  // OR(||)
		  

	        System.out.println("\n--- 2. OR (||) ---");
	        
	        if (hasPassport || hasVisa) {
	        	System.out.println("Can travel to abroad.");
	        } else {
	        	System.out.println("Cannot travel abroad.");
	        }
	        
	        System.out.println("\n--- 3. NOT (!) ---");
	        
	        if(!isRaining) {
	        	System.out.println("We can walk.");
	        } else {
	        	System.out.println("Stay at home");
	        }
	        
	     //Combination of AND, OR, NOT
	        
	        int salary = 60000;
	        boolean hasExperience = true;
	        boolean hasDegree = false;
	       
	        System.out.println("\n----Combination of Logical Operators-----");
	        
	        if(salary > 60000 && hasExperience || hasDegree) {
	        	System.out.println("Eligible for Job.");
	        	
	        } else {
	        	System.out.println("Not eligible for JOb.");
	        }        
		  
		  
	}

}

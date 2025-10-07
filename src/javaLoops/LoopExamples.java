package javaLoops;

public class LoopExamples {

	public static void main(String[] args) {
		
		System.out.println("===Java Loos Statements===");
		
		//1. For loop
		
		System.out.println("\n --- 1. For Loop");
		for(int i =1; i<=5; i++) {
			System.out.println("For loop iteration: " + i);
		}
		

        // 2. WHILE LOOP
		System.out.println("\n ----2. While loop.");
		int j = 1;
		while (j<=5) {
			System.out.println("While loop iteration: " + j);
			j++;
		}
		
		 // 3. DO-WHILE LOOP
		System.out.println("\n ---- 3. Do-while loop.----");
		int k = 1;
		do {
			System.out.println("Do-while loop iteration: " + k);
			k++;
		} while (k <= 5);
		
		//4. Nested loops
		System.out.println("\n --- 4. nested for looop");
		for(int m = 1; m<3; m++) {
			for(int n =1; n<3; n++) {
				System.out.println((m * n) + "\t");
			}
			
			System.out.println();
		}
		
		// 5. ENHANCED FOR LOOP (for-each)
		System.out.println("\n--- 5. Enhanced for loop---");
		int[] numbers = {10,20,30,40,50};
		for (int num : numbers) {
			System.out.println("Number is: " + num);
		}
		

        // 6. FOR LOOP WITH BREAK
		System.out.println("\n---- 6. For loop with break-----");
		for(int i = 1; i <= 10; i++) {
			if(i == 6) {
				System.out.println("Break at i = " + i);
				break;
			}
			System.out.println("i = "+ i);
		}
		
		   // 8. NESTED LOOP WITH BREAK LABEL
		System.out.println("\n--- 8. Nested loop with break label-----");
		  outer:
			  for(int a =1; a <= 3; a++) {
				  for(int b = 1; b <= 3; b++) {
					  if(a == 2 && b == 2) {
					  System.out.println("Breaking outer loop at a =" + a + "b" +b );
					  break outer;
					
					  }
					  System.out.println("a=" + a + ", b=" + b);
					  
				  }

			  }
		  
		// 9. NESTED LOOP WITH CONTINUE LABEL
		  System.out.println("\n----- 10. Nested loop with continue label----");
		  outer:
			  for (int a = 1; a <= 3; a++) {
				  for(int b = 1; b <= 3; b++) {
					  if (a == 2 && b ==2) {
						  
						  System.out.println("Skipping remaining inner loop at a=" + a + ", b=" + b);
						  continue outer;
						  
					  }
					  System.out.println("a=" + a + ", b=" + b);
					  
				  }
			  }
		// 10. LOOP WITH LOGICAL CONDITION
		  System.out.println("\n----10. Loop with multiple conditions.---");
		  int p = 1;
		  while (p <= 10 && p % 2 == 1) {
			  System.out.println("Odd number in loop: "+p);
			  p += 2;
			  
		  }
		  

		
		
	}

}

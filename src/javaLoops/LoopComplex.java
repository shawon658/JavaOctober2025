package javaLoops;

public class LoopComplex {

	public static void main(String[] args) {
		System.out.println("==== Complex loops.===");
		
		// 1. Print Fibonacci Sequence using FOR loop
		System.out.println("\n-- 1. Fibonacci Series(First 10 numbers:");
		int a = 0;
		int b = 1;
		
		for (int i = 1; i <= 10; i++) {
			System.out.println(a+ " ");
			int next = a + b;
			a = b;
			b = next;
		}
		  // 2. Factorial using WHILE loop
		System.out.println("\n\n 2. Fatorial of 6:");
		int n = 6;
		int fact = 1;
		while(n>0) {
			fact *= n;
			n--;
		}
		System.out.println("Factorial = "+ fact);
		
		// 3. Reverse a number using DO-WHILE loop
		
		System.out.println("\n 3. Reverse a number (12345):");
		int num = 12345;
		int rev = 0;
		
		do {
			int digit = num % 10;
			rev = rev * 10 + digit;
			num /= 10;
		} while (num >9);
		System.out.println("Reversed = " + rev);
		
		// 4. For-each loop with String Array
		
		System.out.println("\n 4. For-Each Loop (Employee Names):");
		String[] employees = {"Alex", "Jamil","Shawon","David"};
		for (String emp : employees) {
			System.out.println("Employees: " + emp);
		}
		
		// 5. Nested Loop - pattern printing
		System.out.println("\n5️⃣ Pyramid Pattern:");
        int rows = 10;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
     // 6. Multiplication Table (Nested For Loop)
        System.out.println("\n 6. Multiplication Table (1-5)");
        for (int i = 1; i <= 20; i++) {
        	for(int j = 1; j <= 10; j++) {
        		System.out.println(i + " * " + j+ " = " + (i * j));
        	}
        	System.out.println();
        }
        
     // 7. BREAK & CONTINUE Example
        System.out.println("\n7️ Break & Continue (Numbers 1-10, skip 5, stop at 8):");
        for (int i = 1; i <= 10; i++) {
        	if (i == 5) continue;
        	if (i == 8) break;
        	System.out.println(i + " ");
        }

        // 8. Searching in Array
        System.out.println("\n 8. Search in Array (Find 35)");
        int[] numbers = {10, 20, 35, 50, 75};
        int target = 35;
        boolean found = false;
        for(int val : numbers) {
        	if (val == target) {
        		found = true;
        		System.out.println("Found "+ target);
        		break;
        	}
        }
        if (!found) System.out.println("Not Found!");
        
        // 9. 2D Array Sum (Matrix)
        System.out.println("\n 9. Sum of Matrix: ");
        int[][] matrix = {
        		{1,2,3},
        		{4,5,6},
        		{7,8,9}
        };
        int sum = 0;
        for(int[] row : matrix) {
        	for(int value : row) {
        		sum += value;
        	}
        }
        System.out.println("Matrix sum: " + sum);
        
        //ATM Transactions (While)
        
        System.out.println("\n 10. ATM Transaction Simulation:");
        int balance = 200;
        int[] withdraws = {30,50,70,100};
        int index = 0;
        
        while(index < withdraws.length && balance > 0) {
        	int amount = withdraws[index];
        	if(amount <= balance) {
        		balance -= amount;
        		System.out.println("Withdrawn" + amount + " | Remaining Balance: " + balance);
        		
        		
        	}else {
        		System.out.println("Transaction Failed: Insufficient balance.");
        		
        	}
        	index++;
        }
        
	}
	
	

	
	

}

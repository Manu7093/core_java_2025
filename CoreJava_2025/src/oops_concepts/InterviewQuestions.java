package fundamental;

public class InterviewQuestions {

	//swap two values using third variable
	public static void swapValuesUsing3rdVariable() {
		System.out.println("--------------------using3rdVariable-------------------");
		int a = 100; 
		int b = 200;
		
		System.out.println("Before Swapping A value: " + a);
		System.out.println("Before Swapping B value: " + b);
		
		int c = a;
		a = b;
		b = c;
		System.out.println("After Swapping A value: " + a);
		System.out.println("After Swapping B value: " + b);	
		
	}
	 
	//swap two values without using third variable
	
	public static void swapValuesWithoutUsing3rdVariable() {
		System.out.println("--------------------withoutusing3rdVariable-------------------");
		int a = 100; 
		int b = 200;
		
		System.out.println("Before Swapping A value: " + a);
		System.out.println("Before Swapping B value: " + b);
		
		a = a + b;//100 + 200 = 300
		b = a - b;//300 - 200 = 100
		a = a - b;//300 - 100 = 200
		System.out.println("After Swapping A value: " + a);
		System.out.println("After Swapping B value: " + b);	
		
	}
	
	//swap two Strings without using third variable
	
		public static void swapStringValuesWithoutUsing3rdVariable() {
			System.out.println("--------------------swapStringwithoutusing3rdVariable-------------------");
			
			String string1 = "Hello"; 
			String string2 = "Java";
			
			System.out.println("Before Swapping string1 value: " + string1);
			System.out.println("Before Swapping string2 value: " + string2);
			
			string1 = string1 + string2; //HelloJava
			string2 = string1.replace(string2 ,"");
            string1 = string1.replace(string2 ,"");
			System.out.println("After Swapping string1 value: " + string1);
			System.out.println("After Swapping string2 value: " + string2);	
			
			
		}

 // print odd numbers between 1 to 20
		
		public static void printOddNumbers(int startingValue , int endingValue) {
			System.out.println("--------------------print odd numbers between 1 to 20-------------------");
			
			for (int i=startingValue; i<=endingValue; i++ ) {
				
				if(i%2==1) {
					System.out.println(i+" ");
				}
								
			}
			System.out.println();
		}
		
 // print even numbers between 1 to 20
		
		public static void printEvenNumbers(int startingValue , int endingValue) {
			System.out.println("--------------------print even numbers between 1 to 20-------------------");
			
			for (int i=startingValue; i<=endingValue; i++ ) {
				
				if(i%2==0) {
					System.out.println(i+" ");
				}
								
			}
			System.out.println();
		}	
		
// write a program to check given number is prime or not 
	 // Prime number(number is divide by 1 or itself) it is a prime number
		public static void checkPrimeNumber(int givenNumber) {
			System.out.println("--------------------check the given number is prime or not-------------------");
			
			int count=0;
			for(int i=1; i<=givenNumber; i++) {
				if(givenNumber % i ==0) {
					count++;
				}
			}
			if(count<=2) {
				System.out.println(givenNumber +" is a prime number");
			}else {
				System.out.println(givenNumber +" is not a prime number");
			}
			
		}
// write a program to print prime numbers between the given range
		 // Prime number(number is divide by 1 or itself) it is a prime number
			public static void printPrimeNumberBetweenGivenrange(int startingValue, int endingValue) {
				System.out.println("--------------------print the numbers between given range-------------------");
				System.out.println("Prime Number between"+startingValue+" and "+endingValue+" are: ");
				for (int i = startingValue; i <= endingValue; i++) {
				int count=0;	

				for(int j = 1; j<= i; j++) {
					if(i % j ==0) {
						count++;
					}
				}					
				if(count <= 2) {
					System.out.println(i + " ");					
				}
			}
			System.out.println("");
		}	
// write a program to reverse a number
			public static void reverseNumber(int number) {
				System.out.println("--------------------Reverse a number-------------------");
//				int number =123;
				int revNum = 0;
				
				while(number > 0) {
					int remainder = number%10; // 3, 2, 1
					revNum = (revNum*10)+ remainder; //0+3, 30+2, 320+1
					number = number/10; //12, 1 , 0
				}
				
				System.out.println(revNum);
			}	
// write a program to reverse a number
			public static void reverseNumber2(int number) {
				System.out.println("--------------------Reverse a number-------------------");
				
				String numstr = String.valueOf(number);
				String revNumbStr = "";
				for(char eachChar : numstr.toCharArray()) {
					revNumbStr = eachChar + revNumbStr; // 1 , 21, 321
				}
				    
				
							
//				System.out.println(Integer.parseInt(revNumbStr));
				System.out.println(revNumbStr);
			}	
// write a program to reverse a string
				public static void reverseString(String str) {
					System.out.println("--------------------Reverse a string-------------------");
							
					String revStr = "";
					for(char eachChar : str.toCharArray()) {
						revStr = eachChar + revStr;
					}
							    
							
										
//					System.out.println(Integer.parseInt(revNumbStr));
					System.out.println(revStr);
						}			
//				a%10 = 3;
//				a = a/10 =12
//				a%10 -> 2
//				a%10 = 1;
				
//				3*10 = 30;
//				(30+2)*10 = 320
//				320+1 = 321
				
//				123 -> 321
		
//write a program to check the given number is palindrome or not
				public static void checkPalindromeNumber(int num) {
					System.out.println("--------------------check a palindrome -------------------");
//					int number =123;
					int tempNum = num;
					int revNum = 0;
					
					while(tempNum > 0) {
						int remainder = tempNum%10; // 3, 2, 1
						revNum = (revNum*10)+ remainder; //0+3, 30+2, 320+1
						tempNum = tempNum/10; //12, 1 , 0
					}
					
					if(num == revNum) {
						System.out.println(num+ " : is a palindrome");
						
					}else {
						System.out.println(num+ " : is not a palindrome");
					}
					
					

				}
//write a program to check the given number is palindrome or not
				//hello : olleh : is not a palindrome
				//malayalam : malayalam : is a palindrome
				public static void checkStringPalindrome(String str) {
					System.out.println("--------------------check a string palindrome -------------------");
//					int number =123;
					String revStr = "";
					for(char eachChar : str.toCharArray()) {
						revStr = eachChar + revStr;
					}
							    
							
										
//					System.out.println(Integer.parseInt(revNumbStr));
					if(str.equals(revStr)) {  //== is getting issue so we need to equals method
						System.out.println(str+ " is a palindrome");
						
					}else {
						System.out.println(str+ " is not a palindrome");
					}
					
					

				}
			// 123 - 321 : not palindrome
			// 121 - 121 : palindrome
			
			
		public static void main(String[] args) {

//		swapValuesUsing3rdVariable();

//		swapValuesWithoutUsing3rdVariable();
		
//		swapStringValuesWithoutUsing3rdVariable();
		
//		printOddNumbers(1,20);
		
//		printEvenNumbers(1,20);
		
//		checkPrimeNumber(3);
		
//		printPrimeNumberBetweenGivenrange(1,100);
		
//		reverseNumber(100);
//		reverseNumber2(100);
//		reverseString("Hello");	
//		checkPalindromeNumber(121);	
//		checkStringPalindrome("hello");
		checkStringPalindrome("malayalam");
	}
}

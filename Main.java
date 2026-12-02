package problem2;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Palidrome");
		//get a number from user and check whether it is a palidrome
		int number = 0;
		Scanner scanner = new Scanner(System.in);
		number = scanner.nextInt();
		if(number<0) {
			System.out.println(false);
		}
		else if(number>0) {
			//Verify whether the number is a palidrome
			int lastDigit = 0;
			int reversed = 0;
			while(number>0) {
				lastDigit = number%10;
				reversed = reversed*10 +lastDigit;
				number = number/10;
				
			}
			//Now we have reversed the integer
			System.out.println(reversed);
			if(reversed == number) {
				System.out.println(true);
			}
			else {
				System.out.println(false);
			}
			
		}
		System.out.println();

	}

}

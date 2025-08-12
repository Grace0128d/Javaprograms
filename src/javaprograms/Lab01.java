package javaprograms;

import java.util.Scanner;

public class Lab01 {

	public static void main(String[] args) {
		Scanner n = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int num = n.nextInt();
		if(num%2==0) {
			System.out.println("The number is even ");
		}else {
			System.out.println("The number is odd");
		}
		System.out.println("**using for loop to count from 1 to "+ num +"**");
		for(int i = 1;i<=num;i++) {
			System.out.println(i);
		}
		System.out.println("**using while loop to count from 1 to "+ num+"**10");
		int i = 1;
		while(i<=num) {
			i++;
			System.out.println(i);
		}
		
		
		
	}

}

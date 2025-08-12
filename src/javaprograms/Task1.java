package javaprograms;

import java.util.Scanner;

public class Task1 {
	public static void main(String[] args) {
		Scanner A = new Scanner(System.in);
		System.out.println("Enter Your Name : ");

		String name = A.nextLine();
		System.out.println("Enter your phn no :");
		long number = A.nextLong();

		System.out.println("Your Name is : " + name);
		System.out.println("Your Number is : " + number);

	}

}

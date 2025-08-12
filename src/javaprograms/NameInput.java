package javaprograms;

import java.util.Scanner;

public class NameInput {

	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		System.out.println("Enter Your Name :");

		String name = d.nextLine();
		System.out.println("Enter Your phone No :");
		long number = d.nextLong();

		System.out.println("Your name is :" + name);
		System.out.println("Your phone number is :" + number);
		d.close();

	}

}

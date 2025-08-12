package javaprograms;

import java.util.Scanner;

public class Lab02 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter name : ");
		String name = s.nextLine();
		System.out.println("Enter age : ");
		int age = s.nextInt();
		System.out.println("Your name is :"+ name );
		System.out.println("Your age is :"+ age);

	}

}

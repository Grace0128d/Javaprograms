package javaprograms;

import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {
		Scanner student = new Scanner(System.in);

		System.out.println(" Enter Student Name : ");
		String name = student.nextLine();

		System.out.println("Enter Student Marks : ");
		double marks = student.nextDouble();
		System.out.println("Student Name : " + name);
		System.out.println("Student Marks : " + marks);

	}

}

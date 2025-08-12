package javaprograms;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Lab04 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		System.out.println("The entered number is : "+ num);
		ArrayList<Integer> numb = new ArrayList<Integer>();
		numb.add(1);
		numb.add(2);
		numb.add(3);
		numb.add(4);
		System.out.println(numb);
		Stack<String> name = new Stack<String>();
		name.add("grace");
		name.add("arya");
		name.add("sneha");
		name.add("shrav");
		System.out.println(name);
		

	}

}

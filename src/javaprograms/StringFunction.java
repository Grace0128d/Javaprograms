package javaprograms;

public class StringFunction {
	String name = "Grace";

	public void print() {
		System.out.println(name);
		System.out.println(name.concat(" " + "Rachel"));
	}

	public static void main(String[] args) {
		StringFunction obj = new StringFunction();
		obj.print();
	}

}
package javaprograms;

class Calculatorr {
	Calculatorr(int a, int b) {
		int sum = a + b;
		System.out.println("Addition :" + sum);
	}
	Calculatorr(int a, int b, boolean multiply) {
		int multiplication = a * b;
		System.out.println("Multiplication :" + multiplication);

	}
	Calculatorr(double a, double b) {
		double substraction = a - b;
		System.out.println("Substraction :" + substraction);

	}
}
public class Lab03 {
	public static void main(String[] args) {
		Calculatorr cal1 = new Calculatorr(2, 4);
		Calculatorr cal2 = new Calculatorr(4, 5, true);
		Calculatorr cal3 = new Calculatorr(56.7, 28.6);
	}

}
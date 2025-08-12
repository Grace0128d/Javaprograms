package javaprograms;

public class Lab05 {
	public static void main(String[] args) {
		int[][] choclatebox = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(choclatebox[i][j]);

			}
			System.out.println();

		}
		System.out.println(choclatebox[2][2]);
		String sentence = "i like java programming";
		System.out.println(sentence.length());
		System.out.println(sentence.toUpperCase());
	}
}

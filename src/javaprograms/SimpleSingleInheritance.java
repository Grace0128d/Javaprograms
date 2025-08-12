package javaprograms;


class Father {
	public void property() {
		System.out.println("3 BHK");

	}
}

class Child extends Father {

}

public class SimpleSingleInheritance {
	public static void main(String[] args) {
		Child obj = new Child();
		obj.property();
	}

}

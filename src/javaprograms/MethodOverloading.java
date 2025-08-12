package javaprograms;

class Animal1{
	public void sound() {
		System.out.println("Animal makes sound");
		
	}
	
	
}
class cat extends Animal1{
	public void sound() {
		
		System.out.println("meow");
		
	}
}

public class MethodOverloading {

	public static void main(String[] args) {
		Animal1 obj= new Animal1();
		obj.sound();
		
		
		

	}

}

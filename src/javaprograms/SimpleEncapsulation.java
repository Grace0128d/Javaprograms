package javaprograms;

class Student{
	private String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	private int age;
	
	
}


public class SimpleEncapsulation {

	public static void main(String[] args) {
		Student obj =new Student();
		obj.setName("Grace");
		obj.setAge(19);
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		

	}

}

package javaprograms;

class employee{
	private String name;
	private int ID;
	private double salary;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
}

public class Task6 {

	public static void main(String[] args) {
		employee obj = new employee();
		obj.setName("Grace");
		obj.setID(123456);
		obj.setSalary(70000.0);
		System.out.println(obj.getName());
		System.out.println(obj.getID());
		System.out.println(obj.getSalary());
		
	}

}

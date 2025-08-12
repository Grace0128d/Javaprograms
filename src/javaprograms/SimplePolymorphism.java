package javaprograms;

class cal{
	
	public int add(int a,int b){
		return a+b;
		
	}
	public int add(int a, int b, int c) {
		return a+b+c;
		
	}
	
}

public class SimplePolymorphism {

	public static void main(String[] args) {
		cal obj=new cal();
		System.out.println(obj.add(1, 2));
		System.out.println(obj.add(2,20, 3));
		

	}

}

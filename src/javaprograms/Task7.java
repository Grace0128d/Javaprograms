package javaprograms;

class Printer{
	public void print() {
		System.out.println("prints");
	}
	
}
class Inkjetprinter extends Printer{
	public void print() {
		System.out.println("prints using ink");
	}
}
class Laserprinter extends Printer{
	public void print() {
		System.out.println("prints using laser");
		
	}
}


public class Task7 {

	public static void main(String[] args) {
		Printer obj =new Printer();
		obj.print();
		Printer p = new Inkjetprinter();
		p.print();
		Printer d = new Laserprinter();
		d.print();
		
		
		

	}

}

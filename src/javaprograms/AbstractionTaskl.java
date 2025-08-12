package javaprograms;

abstract class BankAccount{
	abstract void calculateinterest();
	void showsbalance() {
		int balance = 1000;
		System.out.println("Showing balance :"+balance );
	}
		
	
}
class Savingsaccount extends BankAccount{
	void calculateinterest() {
		System.out.println("interest for savings account is 4%");
		
	}
}
class FixedDepositAccount extends BankAccount{
	void calculateinterest() {
		System.out.println("interest is 6%");
		
	}
}








public class AbstractionTaskl {

	public static void main(String[] args) {
		
		BankAccount d = new Savingsaccount();
		d.showsbalance();
		d.calculateinterest();
		BankAccount n = new FixedDepositAccount();
		n.showsbalance();
		n.calculateinterest();
		
		

	}

}

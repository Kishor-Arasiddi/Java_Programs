package Abstraction_Programs;

public class Account_driver {

	
	public static void main(String[] args) {
		Account ob= new Account_implementation();
		System.out.println(ob.get_balance());
		ob.deposit(50000);
		System.out.println(ob.get_balance());
		ob.withdraw(10000);
		System.out.println(ob.get_balance());
	}
}

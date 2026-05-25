package Abstraction_Programs;

public  class Account_implementation extends Account {

	double balance=50000;
	
	public double get_balance() {
		return this.balance;
	}
	
	public void deposit(int amt){
		this.balance=this.balance+amt;
	}
	
	public void withdraw(int amt) {
		this.balance=this.balance-amt;
	}
	
}

package Encapsulation_Programs;

public class Account {
     private int balance=50000;

     public int getbalance() {
    	 return balance;
     }
     
     public int deposit(int amt) {
		return balance=balance+amt; 
     }
     
     public int withdraw(int amt) {
    	 return balance=balance-amt;
     }
     
    public static void main(String[] args){
    	 Account ob=new Account();
    	 System.out.println(ob.getbalance());
    	 ob.deposit(25000);
    	 System.out.println(ob.getbalance());
    	 ob.withdraw(30000);
    	 System.out.println(ob.getbalance());
    	 ob.deposit(5000);
    	 System.out.println(ob.getbalance());
    	 
     }
}
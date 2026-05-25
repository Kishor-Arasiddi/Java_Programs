package demo;

//Write a class train which has methods to book a ticket,get status(no of seats) and get fare information of train running under indian railways
public class problem1 {
	
	static int trainNo;
	
	public problem1(int trainNo) {
		problem1.trainNo=trainNo;
	}
	
	public static void bookTicket(String from,String to) {
		System.out.println("Ticket booked in train number:"+trainNo+" from "+from+" to "+to);
	}
	
	public static void getStatus() {
		System.out.println("Train number:"+trainNo+" is running today");
	}
	
	public static void getFare(String from,String to) {
		System.out.println("Ticket fare in train number:"+trainNo+" from "+from+" to "+"= 425");
	}
	
	public static void main(String[] args) {
		new problem1(598743);
		bookTicket("Gadag", "Bengaluru");
		getStatus();
		getFare("Gadag", "Bengaluru");
	}
	}


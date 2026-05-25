package demo;

public class Main {

	    public static void main(String[] args) {
	        int num = 12345;
	        while (num != 0) {
	            int lastDigit = num % 10;
	            System.out.println("Last digit: " + lastDigit);
	            num = num / 10;  // Reduces the number
	            System.out.println(num);
	        }
	    }
	}



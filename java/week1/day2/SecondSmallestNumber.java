package week1.day2;

import java.util.Iterator;

public class SecondSmallestNumber {
	public static void main(String[] args) {
		int arr[]= {23,45,67,32,89,22};
		
		int smallest=Integer.MAX_VALUE;
		int secondSmallest=Integer.MAX_VALUE;
		
		for (int num : arr) {
			if(num<smallest) {
				secondSmallest=smallest;
				smallest=num;
			}
			else if (num<secondSmallest && num!=smallest) {
				secondSmallest=num;
			}		
			}
		System.out.println("Second smallest number is: " + secondSmallest);
	}
}

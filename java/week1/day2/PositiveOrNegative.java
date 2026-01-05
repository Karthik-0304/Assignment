package week1.day2;

public class PositiveOrNegative {
	public void postiveornegative(int n) {
		if (n==0) {
			System.out.println("The number is neither positive nor negative");
		}
		else if(n>0){
			System.out.println("The number is positive");
		}
		else {
			System.out.println("The number is negative");
		}
	}

	public static void main(String[] args) {
		int n=17;
		PositiveOrNegative posorneg =new PositiveOrNegative();
		posorneg.postiveornegative(n);
		
	}
}

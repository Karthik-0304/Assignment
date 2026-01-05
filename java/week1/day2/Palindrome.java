package week1.day2;

public class Palindrome {
	public static void main(String[] args) {
		int temp=0;
		int rem;
		int n=34343;
		int s=n;
		while (s>0) {
			rem=s%10;
			temp=(temp*10)+rem;
			s=s/10;
		}
		if (temp==n) {
			System.out.println("Palindrome number");
		}
		else {
			System.out.println("Not Palindrome number");
		}
	}
}

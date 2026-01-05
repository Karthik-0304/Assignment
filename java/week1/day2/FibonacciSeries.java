package week1.day2;

public class FibonacciSeries {
	
	public void fibser(int n) {
		int a=0,b=0,c=1;
		while(n>0) {
			a=b;
			b=c;
			c=a+b;
			System.out.print(a+" ");
			n--;
		}
	}

	public static void main(String[] args) {
		int n=8;
		FibonacciSeries obj1=new FibonacciSeries();
		obj1.fibser(n);
	}
}

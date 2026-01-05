package week1.day2;

public class NegToPos {
	public void negtopos(int n) {
		if (n<0) {
			System.out.println(n*-1);
		}
		else {
			System.out.println(n);
		}
	}
	public static void main(String[] args) {
		int n=17;
		NegToPos ob1=new NegToPos();
		ob1.negtopos(n);
	}

}

package week1.day2;

public class FindFirstMissingElementInAnArray {
	public static void main(String[] args) {
		// Here is the input
		int[] arr = {1,2,3,4,7,6,8};

		int len=arr.length;
		for (int i=0;i<len-1;i++) {
			if(arr[i+1]-arr[i]!=1) {
				System.out.println(arr[i]+1);
				break;
			}
		}
	}
}

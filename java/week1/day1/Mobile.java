package week1.day1;

public class Mobile {
	public void makecall(String mobileModel,float mobileWeight) {
		System.out.println("The model of the mobile is "+mobileModel);
		System.out.println("The weight of the mobile is "+mobileWeight);
	}
	
	public void sendMsg(boolean isFullCharged,int mobileCost) {
		System.out.println("PPhone is fully charged "+isFullCharged);
		System.out.println("Weigth of the mobile is "+mobileCost);
	}
	
	public static void main(String[] args) {
		Mobile mobile=new Mobile();
		mobile.makecall("Vivo", 123);
		mobile.sendMsg(true, 12);
		System.out.println("This is my mobile");
		}

}

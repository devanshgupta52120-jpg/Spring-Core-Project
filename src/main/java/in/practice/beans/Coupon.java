package in.practice.beans;

public class Coupon {
	private String code;

	public Coupon(String code) {
		this.code = code;
	}
	public void display() {
		System.out.println("Coupon: " + code);
	}
	
}

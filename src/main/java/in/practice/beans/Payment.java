package in.practice.beans;

public class Payment {
	private String mode;
	private String provider;
	
	public Payment() {
		System.out.println("Payment beans created...");
	}
	public Payment(String mode) {
		this.mode = mode;
	}
	public Payment(String mode, String provider) {
		this.mode = mode;
		this.provider = provider;
	}
	public Payment(int mode) {
		this.mode = String.valueOf(mode);
	}
	
	public void display() {
		System.out.println("Payment mode: " + mode);
		System.out.println("Payment provider: " + provider);
	}
}

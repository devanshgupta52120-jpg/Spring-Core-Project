package in.practice.beans;

public class Order {
	private int orderId;
	private double amount;
	private Customer customer;
	private Coupon coupon;
	
	public Order() {
		System.out.println("Order bean initialized...");
	}
	public Order(int orderId, double amount, Customer customer) {
		this.orderId = orderId;
		this.amount = amount;
		this.customer = customer;
	}
	
	public void setCoupon(Coupon coupon) {
		this.coupon = coupon;
	}
	public void display() {
		System.out.println("Order ID: " + orderId);
		System.out.println("Amount : " + amount);
		customer.display();
		coupon.display();
	}
	public void init() {
		System.out.println("Order bean initialized...");
	}
	public void destroy() {
		System.out.println("Order bean destroyed...");
	}
}

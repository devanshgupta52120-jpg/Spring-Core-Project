package in.practice.beans;

public class Order {
	private int orderId;
	private double amount;
	private Customer customer;
	
	public Order(int orderId, double amount, Customer customer) {
		System.out.println("Order bean initialized...");
		this.orderId = orderId;
		this.amount = amount;
		this.customer = customer;
	}
	public void display() {
		System.out.println("Order ID: " + orderId);
		System.out.println("Amount : " + amount);
	}
	public void init() {
		System.out.println("Order bean initialized...");
	}
	public void destroy() {
		System.out.println("Order bean destroyed...");
	}
}

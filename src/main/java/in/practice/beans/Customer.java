package in.practice.beans;

import java.util.jar.Attributes.Name;

public class Customer {
	private int id;
	private String name;
	private Address addr;
	
	public Customer(int id, String name, Address addr) {
		this.id = id;
		this.name = name;
		this.addr = addr;
	}

	public Customer() {
		System.out.println("Customer bean is created...");
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddr() {
		return addr;
	}

	public void setAddr(Address addr) {
		System.out.println("Address injected in customer");
		this.addr = addr;
	}
	
	public void display() {
		System.out.println("Customer Id: " + id);
		System.out.println("Customer name: " + name);
		addr.display();
	}
}

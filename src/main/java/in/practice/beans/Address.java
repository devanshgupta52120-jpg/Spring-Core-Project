package in.practice.beans;

public class Address {
	private String city;
	private String state;
	
	public Address() {
		System.out.println("Address bean is created...");		
	}
	public Address(String city,String state){
		this.city = city;
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public void display() {
		System.out.println("City: " + city);
		System.out.println("State: " + state);
	}
	
}

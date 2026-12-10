package in.practice.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.practice.beans.Order;
import in.practice.beans.Payment;


public class UseBeans{
	public static void main(String[] args) {
		ClassPathXmlApplicationContext container = new ClassPathXmlApplicationContext("in/practice/resources/beanconfig.xml");
		System.out.println("Container get started....");
		Order order = container.getBean("order", Order.class);
		order.display();
		
		Order order1 = container.getBean("order", Order.class);
		Order order2 = container.getBean("order", Order.class);
		
		System.out.println("Same Order Object? " + (order1 == order2));
		
		Payment payment1 = container.getBean("payment", Payment.class);
		Payment payment2 = container.getBean("payment", Payment.class);
		System.out.println("Same Payment Object? " + (payment1 == payment2));
		
		container.close();
	}
}
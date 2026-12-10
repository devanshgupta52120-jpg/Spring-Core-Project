package in.practice.main;

import java.awt.CardLayout;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.practice.beans.Order;


public class UseBeans{
	public static void main(String[] args) {
		ClassPathXmlApplicationContext container = new ClassPathXmlApplicationContext("in/practice/resources/beanconfig.xml");
		System.out.println("Container get started....");
		Order order = container.getBean(Order.class);
		
	}
}
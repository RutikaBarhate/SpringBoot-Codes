package main;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import FirstApp.Car;
public class App {

	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		Car car = context.getBean(Car.class);
		car.Drive();
	}

}

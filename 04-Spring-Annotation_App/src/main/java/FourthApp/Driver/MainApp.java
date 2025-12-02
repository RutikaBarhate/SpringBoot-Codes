package FourthApp.Driver;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import FourthApp.Motor;
import FourthApp.Config.AppConfig;
 
public class MainApp {

	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(FourthApp.Config.AppConfig.class);
		
		Motor m1 = context.getBean(Motor.class);
		System.out.println(m1.hashCode());
		
		Motor m2 = context.getBean(Motor.class);
		System.out.println(m2.hashCode());
	}

}

package Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import ThirdApp.Motor;

public class MainApp {

	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		Motor motor = context.getBean(Motor.class);
		motor.doWork();
		
		ConfigurableApplicationContext cfg = (ConfigurableApplicationContext)context;
		cfg.registerShutdownHook();
	}

}

package FourthApp.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import FourthApp.Robot;

@Configuration
@ComponentScan(basePackages = {"FourthApp"})
public class AppConfig 
{
		public AppConfig() 
		{
			System.out.println("AppCongif Constructor");
		}	
		
		@Bean
		public Robot buildRobot()
		{
			Robot r = new Robot();
			return r;
		}
}

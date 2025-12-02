package FifthApp.in.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import FifthApp.in.Config.AppConfig;
import FifthApp.in.Service.ReportService;

public class TestApp {

	public static void main(String[] args) 
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		ReportService service = context.getBean(ReportService.class);
		service.Generate();
	}

}

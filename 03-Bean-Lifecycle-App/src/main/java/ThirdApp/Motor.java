package ThirdApp;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Motor 
{
	public Motor()
	{
		System.out.println("Motor Constructor called....");
	}
	
	 @PostConstruct
	public void m1() throws Exception
	{
		System.out.println("Motor Started");
	}
	
	public void doWork()
	{
		System.out.println("Motor Putting Water");
	}
	
	@PreDestroy
	public void m2() throws Exception
	{
		System.out.println("Motor Destroy");
	}
}

package Sixth.in.Runner;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Engine 
{

	public Engine() 
	{
		System.out.println("Engine Constructor called");
	}
	
	@PostConstruct
	public void init()
	{
		System.out.println("Init () Method Called");
	}
	
	
	@PreDestroy
	public void destroy()
	{
		System.out.println("Distroy() Method Called");
	}
	
}

package in.spring;

import java.security.PublicKey;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.spring.util.PwdUtil;

@SpringBootApplication
public class Application {

	public static void main(String[] args) 
	{
		SpringApplication.run(Application.class, args);
		
		
	}
	
	@Bean
	public PwdUtil getInstace()
	{
		return new PwdUtil();
	}

}

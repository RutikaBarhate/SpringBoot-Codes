package RESTAPI.in.rest;

import java.security.PublicKey;

import org.omg.CORBA.Environment;
import org.reactivestreams.Publisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetRestController 
{
	@Autowired
	private Environment env;
	
	@GetMapping("/greet")
	public String GreetMsg()
	{
		String port = env.getProperty("server.port");
		return "Good morning";
	}
}

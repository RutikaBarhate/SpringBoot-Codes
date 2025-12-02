package RESTAPI.in.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import RESTAPI.in.GreetFiegnClient;

@RestController
public class WelcomeRestController 
{
	@Autowired
	private GreetFiegnClient greetClient;

	@Autowired
	private Environment env;
	
	@GetMapping("/welcome")
	public String WelcomMsg()
	{
		return "Welcome to Nashik";
	}
}

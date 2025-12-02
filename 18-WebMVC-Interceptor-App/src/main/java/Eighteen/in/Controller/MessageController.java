package Eighteen.in.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class MessageController 
{
	@GetMapping("/welcome")
	public String getWelcomeMsg()
	{
		return "Welcome To Interceptor";
	}
	
	
	@GetMapping("/greet")
	public String getGreetMsg()
	{
		return "Good Morning";
	}
}

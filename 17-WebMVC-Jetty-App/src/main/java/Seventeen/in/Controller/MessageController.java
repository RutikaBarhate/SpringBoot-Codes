package Seventeen.in.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MessageController 
{
	@GetMapping("/welcome")
	@ResponseBody
	public String getWelcomeMsg(Model model)
	{
		//String msg = "Welcome to Nashik";
		return "Welcome To Nashik"; 
	}
	
	@GetMapping("/greet")
	public String getGreetMsg(Model model)
	{
		model.addAttribute("msg" , "Good Morning");
		return "index";
	}
}

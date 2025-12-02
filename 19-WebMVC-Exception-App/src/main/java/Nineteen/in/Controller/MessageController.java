package Nineteen.in.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller 
public class MessageController 
{
	@GetMapping("/welcome")
	@ResponseBody
	public String getWelcomeMsg()
	{
		String msg = "Welcome To Spring Exception";
		int i = 10/0;
		return msg;
	}
	
	@GetMapping("/greet")
	@ResponseBody
	public String getGreetMsg()
	{
		String msg = "Good Morning";
		return msg;
	}
	@ExceptionHandler(value = ArithmeticException.class)
	public ModelAndView handleAE(ArithmeticException ex)
	{
		ModelAndView mv = new ModelAndView();
		mv.setViewName("error");
		return mv;
	}
}

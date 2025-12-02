package Fourteen.in.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import Fourteen.in.Binding.User;
import org.springframework.ui.Model;


@Controller
public class UserController 
{
	@GetMapping("/")
	public String loadForm()
	{
		return "index";
	}
	
	@PostMapping("/user")
	public String handleSubmitBtn(User user, Model model) {

		System.out.println(user);
		
		// save in database

		model.addAttribute("msg", "User Saved");

		return "index";
	}
}

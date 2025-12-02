package RESTAPI.in.rest;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import RESTAPI.in.binding.User;

@RestController
public class UserRestController
{
	@GetMapping("/user")
	public ResponseEntity<User> getUser()
	{
		User user = new  User (101 , "Rutika" , "rutika@gmail.com");
		user.add(linkTo(methodOn(UserRestController.class).getUser()).withSelfRel());
		return new ResponseEntity<User>(user , HttpStatus.OK);
		
	}
}

package RESTAPI.in.restController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import RESTAPI.in.exception.CustomerNotFoundException;

@RestController
public class CustomerRestController 
{
	@GetMapping("/customer/{customerId}")
	public String getCustomerName(@PathVariable Integer customerId) throws Exception
	{
		if(customerId>= 100)
		{
			return "John";
		}
		else {
			{
				throw new CustomerNotFoundException("Customer Invalid Id");
			}
		}
		
		
	}
}

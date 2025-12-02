package Spring.in.util;

import java.io.File;

import com.google.gson.Gson;

//import com.fasterxml.jackson.databind.ObjectMapper;

import Spring.in.binding.Address;
import Spring.in.binding.Passenger;

public class JavatoJson 
{
	public static void main(String[] args) throws Exception
	{
		Address addr = new Address();
		addr.setCity("Nashik");
		addr.setState("Maharashtr");
		addr.setCountry("India");
		
		
		
		Passenger p = new Passenger();
		p.setName("Rutika");
		p.setFrom("Nashik");
		p.setTo("Pune");
		p.setGender("Female");
	    p.setAddr(addr);
		
		/*ObjectMapper mapper = new ObjectMapper();
		mapper.writeValue(new File("passenger.json"), p);*/
	    
	    Gson gson = new Gson();
	    String json = gson.toJson(p);
	    System.out.println(json);
		
		System.out.println("Done....");
	}
}

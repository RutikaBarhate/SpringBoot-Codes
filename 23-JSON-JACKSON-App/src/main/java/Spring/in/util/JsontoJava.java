package Spring.in.util;

import java.io.File;
import java.io.FileReader;

import com.google.gson.Gson;

//import com.fasterxml.jackson.databind.ObjectMapper;

import Spring.in.binding.Passenger;

public class JsontoJava 
{
	public static void main(String[] args) throws Exception
	{
		/*ObjectMapper mapper = new ObjectMapper();
		Passenger p = mapper.readValue(new File("passenger.json"), Passenger.class);
		System.out.println(p);*/
		
		Gson gson = new Gson();
		Passenger p = gson.fromJson(new FileReader("passenger.json"), Passenger.class);
		System.out.println(p);
	}
}

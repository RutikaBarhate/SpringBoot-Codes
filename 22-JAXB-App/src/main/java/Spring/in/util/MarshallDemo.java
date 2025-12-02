package Spring.in.util;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import Spring.in.binding.Address;
import Spring.in.binding.Person;

public class MarshallDemo 
{
	public static void main(String[] args) throws JAXBException 
	{
		Address addr = new Address();
		addr.setCity("Nashik");
		addr.setState("Maharashtra");
		addr.setCountry("India");
		
		
		Person p = new Person();
	    p.setId(101);
	    p.setName("Rutika");
	    p.setMail("rutikabarhate@gmail.com");
	    p.setGender("Female");
	    p.setAddr(addr);
		
		JAXBContext context = JAXBContext.newInstance(Person.class);
		Marshaller marshaller = context.createMarshaller();
		marshaller.marshal(p, new File("person.xml"));
		
		System.out.println("Done....");
	}
}

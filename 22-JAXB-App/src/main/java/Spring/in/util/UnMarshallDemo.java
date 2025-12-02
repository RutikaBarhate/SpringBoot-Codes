package Spring.in.util;

import java.awt.image.renderable.ContextualRenderedImageFactory;
import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import Spring.in.binding.Person;

public class UnMarshallDemo 
{
	public static void main(String[] args) throws Exception
	{
		
		JAXBContext context = JAXBContext.newInstance(Person.class);
		Unmarshaller unmarshaller = context.createUnmarshaller();
		Person p = (Person) unmarshaller.unmarshal(new File("person.xml"));
		System.out.println(p);
	}
}

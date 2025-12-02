package RESTAPI.in.binding;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Customer 
{
	private String name;
	private String mail;
	private String gender;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Customer [name=" + name + ", mail=" + mail + ", gender=" + gender + "]";
	}
	
	
}

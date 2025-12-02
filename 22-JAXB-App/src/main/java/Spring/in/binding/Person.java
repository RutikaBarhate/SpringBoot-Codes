package Spring.in.binding;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement
public class Person 
{
	private Integer id;
	private String name;
	private String mail;
	private String gender;
	
	private Address Addr;
	
	
	
	public Integer getId() {
		return id;
	}



	public void setId(Integer id) {
		this.id = id;
	}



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



	public Address getAddr() {
		return Addr;
	}



	public void setAddr(Address addr) {
		Addr = addr;
	}



	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", mail=" + mail + ", gender=" + gender + ", Addr=" + Addr + "]";
	}
	
	
	
}

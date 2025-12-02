package Fourteen.in.Binding;

public class User 
{
	private String Name;
	private String Email;
	private String PhoneNumber;
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getPhoneNumber() {
		return PhoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		PhoneNumber = phoneNumber;
	}
	@Override
	public String toString() {
		return "User [Name=" + Name + ", Email=" + Email + ", PhoneNumber=" + PhoneNumber + "]";
	}
	
	
	
	
}	
	
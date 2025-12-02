package SecondApp;
import SecondApp.*;

public class Car
{
	private IEngine eng;

	/*public Car()
	{
		System.out.println("Car Constructor non para");
	}
	
	public Car(IEngine eng)
	{
		System.out.println("Car Constructor with para");
		this.eng = eng;
	}*/
	
	public void setEng(IEngine eng) 
	{
		System.out.println("setEngine() Called....");
		this.eng = eng;
	}
	
	public void Drive()
	{
		int status = eng.start();
		if(status>=1)
		{
			System.out.println("Journy started..");
		}
		else
		{
			System.out.println("Engine Trouble..");
		}
	}
}

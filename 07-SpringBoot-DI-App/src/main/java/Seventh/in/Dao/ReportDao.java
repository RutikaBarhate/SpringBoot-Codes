package Seventh.in.Dao;

import org.springframework.stereotype.Component;

@Component
public class ReportDao 
{
	public String getNameById(Integer userId)
	{
		if(userId == 100) 
		{
			return "Rutika";
		}
		else if (userId == 101)
		{
			return "Riya";
		}
		else 
		{
			return "Name not found";
		}
	}
}

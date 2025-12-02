package Seventh.in.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Seventh.in.Dao.ReportDao;


@Service
public class ReportService 
{
	private ReportDao reportDao;
	
	
	public ReportService() 
	{
		System.out.println("0- param constructor called");
	}



	@Autowired
	public void setReportDao(ReportDao reportDao) 
	{
		System.out.println("setReportDao() method Called");
		this.reportDao = reportDao;
	}



	public void printName(Integer userId)
	{
		String nameById = reportDao.getNameById(userId);
		System.out.println(nameById);
	}
}

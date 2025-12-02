package FifthApp.in.Report;


import org.springframework.stereotype.Component;

@Component("pdf")

public class PdfReport implements IReport
{
	public void generateReport()
	{
		System.out.println("PdfReport Generate");
	}
}

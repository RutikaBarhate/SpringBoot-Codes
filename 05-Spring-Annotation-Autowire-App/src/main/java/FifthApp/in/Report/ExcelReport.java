package FifthApp.in.Report;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component("excel")
public class ExcelReport implements IReport
{
	public void generateReport()
	{
		System.out.println("ExcelReort Generate");
	}
}

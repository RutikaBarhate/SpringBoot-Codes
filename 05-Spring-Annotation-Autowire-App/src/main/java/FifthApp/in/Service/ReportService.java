package FifthApp.in.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import FifthApp.in.Report.IReport;

@Service
public class ReportService 
{
	
	@Autowired
	@Qualifier("excel")
	public IReport Excelreport;
	
	@Autowired
	@Qualifier("pdf")
	public IReport pdfReport;
	
	public void Generate()
	{
		pdfReport.generateReport();
	}
}

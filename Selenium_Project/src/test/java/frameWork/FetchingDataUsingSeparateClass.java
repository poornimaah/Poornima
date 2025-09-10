package frameWork;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingDataUsingSeparateClass {
	public static void main(String[] args) throws Throwable {
		//step1=path connection
		FileInputStream fis=new FileInputStream("C:\\Users\\ACER\\OneDrive\\Documents\\Excelfilefetching.xlsx");
		//step2 keep workbook in read mode
		Workbook book=WorkbookFactory.create(fis);
		//step 3-navigate in to sheet
		Sheet sheet=book.getSheet("product");
		//step4 naviagte to row
		Row row=sheet.getRow(0);
		//step5navigate to cell
		Cell cell=row.getCell(2);
//	   String excelData=cell.getStringCellValue();
//	   System.out.println(excelData);
		
		//FormatCellValue
		DataFormatter format=new DataFormatter();
		String excelData=format.formatCellValue(cell);
		System.out.println(excelData);

}
}



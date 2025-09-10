package frameWork;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class InsertDataToExcelFile {
    public static void main(String[] args) throws Exception {
        // Step1: Path connection (Open file in read mode first)
        FileInputStream fis = new FileInputStream("C:\\Users\\ACER\\OneDrive\\Documents\\Excelfilefetching.xlsx");

        // Step2: Create workbook in read/write mode
        Workbook book = WorkbookFactory.create(fis);

        // Step3: Navigate to sheet
        Sheet sheet = book.getSheet("product");
      //step4 naviagte to row
      Row row2=sheet.createRow(0);
      //step5navigate to cell
      Cell cell2=row2.createCell(1);
      cell2.setCellValue("Ammu");
    
         
         FileOutputStream fos = new FileOutputStream("C:\\Users\\ACER\\OneDrive\\Documents\\Excelfilefetching.xlsx");
         book.write(fos);
         book.close();



    }}



package handsonworks;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.chrome.ChromeDriver;

public class exceldatahandson {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./DDT/Book1.xlsx");
		Workbook w=WorkbookFactory.create(fis);
		w.getSheet("Sheet1").createRow(0).createCell(0).setCellValue("xyz@selenium.com");
		w.getSheet("Sheet1").createRow(1).createCell(1).setCellValue("12345678");
		FileOutputStream fos=new FileOutputStream("./DDT/Excel_01.xlsx");
		w.write(fos);

		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");

}
}

//package HybridFramework;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.interactions.Actions;
//
//public class DataReadFromExcel {
//
//	public static void main(String[] args) throws IOException, InterruptedException {
//
//		ChromeOptions op = new ChromeOptions();
//		op.addArguments("--remote-allow-origins=*");
//
//		WebDriver d = new ChromeDriver(op);
//
//		d.manage().window().maximize();
//		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//		d.get("https://automationexercise.com");
//		
//		Actions act = new Actions(d);
//
//		Registeration ro = new Registeration(d);
//
//		// Click Signup/Login
//		ro.signup();
//
//		FileInputStream fi = new FileInputStream(
//				"C:\\Users\\faizan\\OneDrive\\Documents\\Credentials.xlsx");
//
//		XSSFWorkbook wk = new XSSFWorkbook(fi);
//
//		XSSFSheet sh = wk.getSheetAt(0);
//
//		for (int i = 1; i <= sh.getLastRowNum(); i++) {
//
//			XSSFRow rw = sh.getRow(i);
//
//			XSSFCell name = rw.getCell(0);
//			XSSFCell email = rw.getCell(1);
//			XSSFCell pwd_p = rw.getCell(2);
//			XSSFCell first_n = rw.getCell(3);
//			XSSFCell last_n = rw.getCell(4);
//			XSSFCell add_rss = rw.getCell(5);
//			XSSFCell st = rw.getCell(6);
//			XSSFCell city = rw.getCell(7);
//			XSSFCell zip_code = rw.getCell(8);
//			XSSFCell mobile_no = rw.getCell(9);
//			
//			ro.registeration_process(name.toString(), email.toString(), pwd_p.toString(), first_n.toString(), last_n.toString(), add_rss.toString(), st.toString(),city.toString(), zip_code.toString(), mobile_no.toString());
//			
//			
//			Actions act = new Actions(d);
//			act.scrollByAmount(0, 400).perform();
//			
//
//
//		}
//
//		wk.close();
//		fi.close();
//
//	}
//
//}






//Optimization Code

package HybridFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DataReadFromExcel {

	public static void main(String[] args) throws IOException {

		// Launch Browser
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--remote-allow-origins=*");

		WebDriver driver = new ChromeDriver(op);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com");

		// Create reusable objects
		Registeration register = new Registeration(driver);
		Actions action = new Actions(driver);

		// Open Signup page
		register.signup();

		// Read Excel
		FileInputStream file = new FileInputStream(
				"C:\\Users\\faizan\\OneDrive\\Documents\\Credentials.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheetAt(0);

		// Read data row by row
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {

			XSSFRow row = sheet.getRow(i);

			register.registrationProcess(
					row.getCell(0).toString(),
					row.getCell(1).toString(),
					row.getCell(2).toString(),
					row.getCell(3).toString(),
					row.getCell(4).toString(),
					row.getCell(5).toString(),
					row.getCell(6).toString(),
					row.getCell(7).toString(),
					row.getCell(8).toString(),
					row.getCell(9).toString());

			action.scrollByAmount(0, 400).perform();
		}

		workbook.close();
		file.close();
		driver.quit();
		
	}
	
}

package Datadriven;

import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webtable {
public static void webr() {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\arunachalam.d\\eclipse-workspace\\SunAutomationFramework\\driver\\chromedriver.exe");
WebDriver driver =new ChromeDriver();
driver.get("https://money.rediff.com/gainers");

WebElement tables = driver.findElement(By.className("dataTable"));
List<WebElement> row = tables.findElements(By.tagName("tr"));

int rowSize = row.size();
XSSFWorkbook wb =new XSSFWorkbook();
XSSFSheet sheet = wb.createSheet("webtable");

for(int i=0;i<rowSize;i++) {
	XSSFRow row2 = sheet.createRow(i);
	List<WebElement> cells;
	
	if(i==0) {
	cells	=row.get(i).findElements(By.tagName("th"));
	}else {
		cells	=row.get(i).findElements(By.tagName("td"));
	}
	for(int j=0;j<cells.size();j++) {
		String cellText = cells.get(j).getText();
	row2.createCell(j).setCellValue(cellText);
	}
}

}
	public static void main(String[] args) {
		webr();

	}

}

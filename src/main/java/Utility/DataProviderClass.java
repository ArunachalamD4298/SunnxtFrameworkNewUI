package Utility;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviderClass {
   @DataProvider (name = "logindatas")
    public Object[][] login() throws IOException {
        return ExcelUtility.readDataFromExcel("Sheet1","C:\\Users\\arunachalam.d\\eclipse-workspace\\SunAutomationFramework\\test-data\\testdata.xlsx");
    }
   
   @DataProvider (name= "invalidUser")
   public Object [][] invalidUserData() throws IOException{
	return ExcelUtility.readDataFromExcel("Sheet1", "C:\\Users\\arunachalam.d\\eclipse-workspace\\SunAutomationFramework\\test-data\\invalidUserID.xlsx");
	   
   }
}

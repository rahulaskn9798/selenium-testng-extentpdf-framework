package utils;

import org.testng.annotations.DataProvider;

public class DataProviderClass {
//Testttst
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        String excelPath = System.getProperty("user.dir") +
                "/src/test/resources/testdata/LoginData.xlsx";

        ExcelUtils excel = new ExcelUtils(excelPath, "LoginData");

        return excel.getData();
    }

}

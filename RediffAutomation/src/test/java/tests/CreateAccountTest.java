package tests;

import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CreateAccountPage;
import pages.LoginPage;
import utils.CommonUtils;
import utils.ConfigReader; // Import added to read properties

public class CreateAccountTest extends BaseTest {

    @Test
    public void verifyCountryDropdown() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickCreateAccount();

        CreateAccountPage accountPage = new CreateAccountPage(driver);

        // 1. Pass Name and ID prefix from config
        accountPage.enterNameAndSelectRediffId(
            ConfigReader.getProperty("fullName"), 
            ConfigReader.getProperty("rediffId")
        );

        // 2. Pass Password from config
        accountPage.enterPassword(ConfigReader.getProperty("testPassword"));

        // 3. Pass Date of Birth from config
        accountPage.selectDOB(
            ConfigReader.getProperty("dobDay"), 
            ConfigReader.getProperty("dobMonth"), 
            ConfigReader.getProperty("dobYear")
        );

        Select countrySelect = accountPage.getCountryDropdown();

        CommonUtils.printDropdownValues(countrySelect);

        // 4. Use the country name from config for selection and assertion
        String expectedCountry = ConfigReader.getProperty("targetCountry");
        countrySelect.selectByVisibleText(expectedCountry);

        String selectedCountry = countrySelect.getFirstSelectedOption().getText();

        System.out.println("Selected Country: " + selectedCountry);

        // Validate using the dynamic variable
        Assert.assertEquals(selectedCountry, expectedCountry);
   }
}
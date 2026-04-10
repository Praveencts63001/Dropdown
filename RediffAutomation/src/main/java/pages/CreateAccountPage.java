package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

public class CreateAccountPage {

    private WebDriver driver;

    @FindBy(xpath = "//input[@placeholder='Enter your full name']")
    private WebElement fullName;

    @FindBy(xpath = "//input[@placeholder='Enter Rediffmail ID']")
    private WebElement rediffId;

    @FindBy(css = "input.btn_checkavail")
    private WebElement checkAvailabilityBtn;

    @FindBy(xpath = "(//input[@type='radio' and contains(@name,'radio_login')])[1]")
    private WebElement firstSuggestedId;

    @FindBy(id = "newpasswd")
    private WebElement password;

    @FindBy(id = "newpasswd1")
    private WebElement confirmPassword;

    @FindBy(css = "select.day")
    private WebElement day;

    @FindBy(css = "select.month")
    private WebElement month;

    @FindBy(css = "select.year")
    private WebElement year;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    public CreateAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Now accepting dynamic parameters
    public void enterNameAndSelectRediffId(String name, String emailPrefix) {
    	
        WaitUtils.waitForElementToBeVisible(driver, fullName).sendKeys(name);
        rediffId.sendKeys(emailPrefix);
        WaitUtils.waitForElementToBeClickable(driver, checkAvailabilityBtn).click();
        WaitUtils.waitForElementToBeClickable(driver, firstSuggestedId).click();
    }

    public void enterPassword(String pwd) {
    	
        WaitUtils.waitForElementToBeVisible(driver, password).sendKeys(pwd);
        confirmPassword.sendKeys(pwd);
    }

    public void selectDOB(String d, String m, String y) {
    	
        WaitUtils.waitForElementToBeVisible(driver, day);
        new Select(day).selectByValue(d);
        new Select(month).selectByValue(m);
        new Select(year).selectByVisibleText(y);
    }

    public Select getCountryDropdown() {
        WaitUtils.waitForElementToBeVisible(driver, countryDropdown);
        return new Select(countryDropdown);
    }
}
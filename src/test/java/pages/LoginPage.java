package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;

    private WebDriverWait wait;
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
       this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }


   /* @FindBy(id="Email")
    WebElement emailId;

    @FindBy(name="Password")
    WebElement password;

    @FindBy(xpath="//button[contains(text(),'Log in')]")
    WebElement loginbutton;
   // @FindBy(xpath = "//input[@id='Email']") */
    @FindBy(xpath="//input[@id='Email']")
    WebElement emailId;

    @FindBy(xpath="//input[@name='Password']")
    WebElement password;

    @FindBy(xpath="//button[contains(text(),'Log in')]")
    WebElement loginButton;

    public void openWebsite(String url)
    {
        System.out.println("Opening website :"+url);
        driver.get(url);
    }

    public void setEmailId(String email)
    {
        System.out.println("email id :"+email);
        wait.until(ExpectedConditions.visibilityOf(emailId));
        emailId.sendKeys(email);
    }

    public void setPassword(String pwd)
    {
        System.out.println("password is :"+pwd);
        password.sendKeys(pwd);
    }

    public void clickLoginButton()
    {
        System.out.println("clicking on login button");
        loginButton.click();
    }
    public void validateUrlbasedOnContent(String url_value)
    {
        String currentUrl=driver.getCurrentUrl();
        System.out.println("The current url is :"+currentUrl);
        Assert.assertTrue(currentUrl.contains(url_value),"The url does not contain"+url_value);

    }

    public void validatePageTitle(String expectedTitle)
    {
        String currentTitle= driver.getTitle();
        System.out.println("The current title is :"+currentTitle);
        Assert.assertEquals(currentTitle,expectedTitle);
    }

}

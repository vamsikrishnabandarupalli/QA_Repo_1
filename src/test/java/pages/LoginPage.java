
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    By userNameTxt = By.name("username");
    By passwordTxt = By.name("password");
    By loginBtn = By.xpath("//input[@value='Log In']");
    By welcomeText = By.xpath("//p[@class='smallText']");
    By errorMsg = By.xpath("//p[@class='error']");


    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameTxt))
                .sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordTxt))
                .sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn))
                .click();
    }

    public String getWelcomeMessage() {
        WebElement welcome =
                wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeText));
        return welcome.getText().trim();
    }


    public String getErrorMessage() {
        WebElement error =
                wait.until(ExpectedConditions
                        .visibilityOfElementLocated(errorMsg));
        return error.getText().trim();
    }
}
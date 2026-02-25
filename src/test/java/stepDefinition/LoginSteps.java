
package stepDefinition;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;

import java.time.Duration;
import java.util.Objects;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;


    @Given("user is on the login page")
    public void user_is_on_login_page() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        loginPage = new LoginPage(driver);
    }


    @When("user enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }
    @And("user clicks on login button")
    public void user_clicks_login_button() {

        loginPage.clickLogin();
    }


    @Then("user should be logged in successfully")
    public void user_logged_in_successfully() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("overview"));
        Assert.assertTrue(
                "User not navigated to Accounts Overview page",
                Objects.requireNonNull(driver.getCurrentUrl()).contains("overview")
        );
    }

    @And("user should see welcome message {string}")
    public void user_should_see_welcome_message(String expectedText) {
        String actualText = loginPage.getWelcomeMessage();
        System.out.println("WELCOME MESSAGE DISPLAYED: " + actualText);
        Assert.assertEquals(expectedText, actualText);
        driver.quit();
    }


    @Then("user should see an error message {string}")
    public void user_should_see_error_message(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        System.out.println("ERROR MESSAGE DISPLAYED: " + actualError);
        Assert.assertTrue("Expected: " + expectedError +
                        "\nActual: " + actualError,
                actualError.contains(expectedError)
        );
        driver.quit();
    }
}
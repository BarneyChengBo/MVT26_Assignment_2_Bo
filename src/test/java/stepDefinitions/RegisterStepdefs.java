package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterStepdefs {
    private WebDriver driver;

    private void waitAndClick(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    @Given("I run the Chrome browser")
    public void iRunTheChromeBrowser() {
        driver = new ChromeDriver();
    }

    @And("I open the target web site {string}")
    public void iOpenTheTargetWebSite(String webAddress) {
        driver.get(webAddress);
    }

    @When("I fill the Birthday box with {string}")
    public void iFillTheBirthdayBoxWith(String birthdayInfo) {
        driver.findElement(By.id("dp")).sendKeys(birthdayInfo);
    }

    @And("I fill the Firstname box with {string}")
    public void iFillTheFirstnameBoxWith(String firstName) {
        driver.findElement(By.id("member_firstname")).sendKeys(firstName);
    }

    @And("I fill the Lastname box with {string}")
    public void iFillTheLastnameBoxWith(String lastName) {
        driver.findElement(By.id("member_lastname")).sendKeys(lastName);
    }

    @And("I fill the Email Address box with {string}")
    public void iFillTheEmailAddressBoxWith(String userEmail) {
        driver.findElement(By.id("member_emailaddress")).sendKeys(userEmail);
    }

    @And("I fill the Confirm Email Address box with {string}")
    public void iFillTheConfirmEmailAddressBoxWith(String userEmailConfirm) {
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys(userEmailConfirm);

    }

    @And("I fill the Password box with {string}")
    public void iFillThePasswordBoxWith(String userPassword) {
        driver.findElement(By.id("signupunlicenced_password")).sendKeys(userPassword);

    }

    @And("I fill the Confirm Password box with {string}")
    public void iFillTheConfirmPasswordBoxWith(String userPasswordConfirm) {
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys(userPasswordConfirm);

    }

    @And("I check the box for Terms and Conditions")

    public void iCheckTheBoxForTAndC() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
    }

    @And("I check the box for Age Confirmation")
    public void iCheckTheBoxForAgeConfirm() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
    }

    @And("I check the box for Code of Ethics and Conduct")
    public void iCheckTheBoxForCodeOfEandC() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(By.id("fanmembersignup_agreetocodeofethicsandconduct")).click();
    }

    @And("I click the {string} button")
    public void iClickTheButton(String joinButton) {
        waitAndClick(By.name(joinButton));
    }

    @Then("I should see the message {string}")
    public void iShouldSeeTheMessage(String expected) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), expected));

        String pageText = driver.findElement(By.tagName("body")).getText();
        assertTrue(pageText.contains(expected),
                "Expected text not found on page: " + expected);
    }


    @Then("I should see warning Last Name is required")
    public void iShouldSeeLastnameWarning() throws InterruptedException {
        Thread.sleep(1000);
        WebElement warning = driver.findElement(By.cssSelector("span[for='member_lastname']"));
        String actual = warning.getText();
        String expected = "Last Name is required";
        assertEquals(expected,actual);
    }

    @Then("I should see warning Password did not match")
    public void iShouldSeeConfirmPasswordWarning() throws InterruptedException {
        Thread.sleep(2000);
        WebElement warning = driver.findElement(By.cssSelector("span[for='signupunlicenced_confirmpassword']"));
        String actual = warning.getText();
        String expected = "Password did not match";
        assertEquals(expected,actual);
    }

    @After
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
    }

    @Then("I should see warning of Terms and Conditions")
    public void iShouldSeeWarningOfTermsAndConditions() throws InterruptedException {
        Thread.sleep(2000);
        WebElement warning = driver.findElement(By.cssSelector("span[for='TermsAccept']"));
        String actual = warning.getText();
        String expected = "You must confirm that you have read and accepted our Terms and Conditions";
        assertEquals(expected,actual);
    }


    @And("the Terms and Conditions is {string}")
    public void theTermsAndConditionsIs(String checkCondition) {
        if(checkCondition.equals("checked")) {
            driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
        }
    }

    @Given("I run the {string} browser")
    public void iRunTheBrowser(String browserName) {
        switch (browserName) {
            case "Chrome" -> driver = new ChromeDriver();
            case "Edge" -> driver = new EdgeDriver();
            case "Firefox" -> driver = new FirefoxDriver();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }
    }
}

package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import utils.DriverFactory;

public class CarLoanSteps {

    WebDriver driver = DriverFactory.getDriver();

    @Given("I open the Car Loan EMI calculator page")
    public void i_open_car_loan_page() {
        driver.get("https://www.moneycontrol.com/personal-finance/tools/carloan-emi-calculator.html");
        removeObstructions();
    }

    @Then("I take a screenshot of the Car Loan page")
    public void i_take_screenshot_carloan() throws Exception {
        utils.ScreenshotUtil.takeScreenshot(driver, "CarLoan");
    }

    private void removeObstructions() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('iframe, .ad, .popup').forEach(e => e.remove());"
            );
        } catch (Exception ignored) {}
    }
}

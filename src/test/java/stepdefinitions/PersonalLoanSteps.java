package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import utils.DriverFactory;
import java.time.Duration;

public class PersonalLoanSteps {

    WebDriver driver = DriverFactory.getDriver();

    @Given("I open the Personal Loan calculator page")
    public void i_open_personal_loan_page() {
        driver.get("https://www.moneycontrol.com/personal-finance/loans/personal-loan/calculator");
        removeObstructions();
    }

    @When("I enter loan amount {string}")
    public void i_enter_loan_amount(String amount) {
        fillInput("amount1", amount);
    }

    @When("I enter loan interest rate {string}")
    public void i_enter_interest_rate(String rate) {
        fillInput("amount2", rate);
    }

    @When("I enter loan tenure {string}")
    public void i_enter_tenure(String tenure) {
        fillInput("amount3", tenure);
    }

    @Then("I take a screenshot of the Personal Loan page")
    public void i_take_screenshot_personal_loan() throws Exception {
        utils.ScreenshotUtil.takeScreenshot(driver, "PersonalLoan");
    }

    @Then("I take a screenshot of the Personal Loan negative result")
    public void i_take_screenshot_personal_loan_negative() throws Exception {
        utils.ScreenshotUtil.takeScreenshot(driver, "PersonalLoan_Negative");
    }

    private void fillInput(String id, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", input);
        input.clear();
        input.sendKeys(value);
    }

    private void removeObstructions() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('iframe, .ad, .popup').forEach(e => e.remove());"
            );
        } catch (Exception ignored) {}
    }
}

package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import utils.DriverFactory;
import java.time.Duration;

public class PFSteps {

    WebDriver driver = DriverFactory.getDriver();

    @Given("I open the PF calculator page")
    public void i_open_pf_calculator_page() {
        driver.get("https://www.moneycontrol.com/personal-finance/tools/provident-fund-calculator.html");
        removeObstructions();
    }

    @When("I enter age {string}")
    public void i_enter_age(String age) {
        driver.findElement(By.id("id_your_age")).sendKeys(age);
    }

    @When("I enter monthly basic salary {string}")
    public void i_enter_basic_salary(String salary) {
        driver.findElement(By.name("basic_salary_monthly")).sendKeys(salary);
    }

    @When("I enter employee contribution {string}")
    public void i_enter_employee_contribution(String empContribution) {
        driver.findElement(By.name("your_contribution")).sendKeys(empContribution);
    }

    @When("I enter employer contribution {string}")
    public void i_enter_employer_contribution(String employerContribution) {
        driver.findElement(By.name("employers_contribuion")).sendKeys(employerContribution);
    }

    @When("I enter annual salary increase {string}")
    public void i_enter_annual_increase(String annualIncrease) {
        driver.findElement(By.name("annual_increase_in_salary")).sendKeys(annualIncrease);
    }

    @When("I enter retirement age {string}")
    public void i_enter_retirement_age(String retireAge) {
        driver.findElement(By.name("intend_to_retire")).sendKeys(retireAge);
    }

    @When("I enter current EPF balance {string}")
    public void i_enter_current_epf_balance(String balance) {
        driver.findElement(By.name("current_epf_balance")).sendKeys(balance);
    }

    @When("I enter current interest rate {string}")
    public void i_enter_interest_rate(String rate) {
        driver.findElement(By.name("current_interest_rate")).sendKeys(rate);
    }

    @And("I click on the calculate button")
    public void i_click_calculate_button() {
        WebDriverWait waitClick = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement calcButton = waitClick.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//img[@src='https://images.moneycontrol.com/images/wealth/calculate.gif']")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", calcButton);
    }

    @When("I submit the PF form without values")
    public void i_submit_pf_form_without_values() {
        i_click_calculate_button();
    }

    @Then("I take a screenshot of the result")
    public void i_take_screenshot_result() throws Exception {
        utils.ScreenshotUtil.takeScreenshot(driver, "PF_Result");
    }

    @Then("I take a screenshot of the negative result")
    public void i_take_screenshot_negative_result() throws Exception {
        utils.ScreenshotUtil.takeScreenshot(driver, "PF_Negative");
    }

    private void removeObstructions() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('iframe, .ad, .popup').forEach(e => e.remove());"
            );
        } catch (Exception ignored) {}
    }
}

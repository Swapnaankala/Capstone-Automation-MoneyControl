package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import utils.DriverFactory;
import java.time.Duration;

public class GratuityFundSteps {

    WebDriver driver = DriverFactory.getDriver();

    @Given("I open the Gratuity Fund calculator page")
    public void i_open_gratuity_fund_page() {
        driver.get("https://www.moneycontrol.com/personal-finance/tools/gratuity-calculator.html");
        removeObstructions();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement yesOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='rdbx openblock']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yesOption);
    }

    @When("I enter last drawn salary {string}")
    public void i_enter_last_drawn_salary(String salary) {
        fillInput(By.id("salary"), salary);
    }

    @When("I enter years of service {string}")
    public void i_enter_years_of_service(String years) {
        fillInput(By.id("year"), years);
    }

    @And("I click on the submit button")
    public void i_click_submit_button() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement calcBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("graduity_calc_btn")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", calcBtn);
    }

    @Then("I take a screenshot of the Gratuity Fund result")
    public void i_take_screenshot_gratuity() throws Exception {
        utils.ScreenshotUtil.takeScreenshot(driver, "GratuityFund");
    }

    private void fillInput(By locator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(locator));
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

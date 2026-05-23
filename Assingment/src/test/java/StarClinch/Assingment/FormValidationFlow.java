package StarClinch.Assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormValidationFlow {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://starclinch.com/express-booking/");
            driver.manage().window().maximize();

            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            System.out.println("Express Booking page loaded");

            // Locate Reserve Now button
            WebElement reserveNow = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//section[@class=\"w-fit mt-6 mb:mt-8 mb-3 mb:mb-8 mx-auto flex justify-center\"]//a")
                    )
            );

            // Scroll to center to avoid click interception
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block: 'center'});", reserveNow);

            // Click once (stable action)
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", reserveNow);

            System.out.println("Reserve Now clicked successfully");

            // Wait for UI response
            Thread.sleep(2000);

            // Validation check (error handling observation)
            boolean validationDisplayed =
                    driver.findElements(By.xpath(
                            "//*[contains(text(),'required') or contains(text(),'valid') or contains(text(),'error')]"
                    )).size() > 0;

            if (validationDisplayed) {
                System.out.println("Validation messages displayed correctly");
            } else {
                System.out.println("No clear validation message found (Observation)");
            }

            System.out.println("Test execution completed");
            
            System.out.println("=== NEGATIVE TEST: Without selecting event duration ===");

         // Click Next without selecting anything
         WebElement nextBtn = wait.until(
                 ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"flex items-center justify-center gap-2 px-1\"]"))
         );

         // Scroll to button
         ((JavascriptExecutor) driver)
                 .executeScript("arguments[0].scrollIntoView({block: 'center'});", nextBtn);

         // Click Next
         ((JavascriptExecutor) driver)
                 .executeScript("arguments[0].click();", nextBtn);

         // Wait for error message
         Thread.sleep(2000);

         // Validate error
         boolean errorDisplayed =
                 driver.getPageSource().contains("Please select an event duration");

         if (errorDisplayed) {
             System.out.println("PASS (Expected FAIL scenario): Validation message displayed correctly");
         } else {
             System.out.println("FAIL: Validation message NOT displayed");
         }
         System.out.println("=== POSITIVE TEST: Select 45 min and proceed ===");

      // Click 45 min option
      WebElement durationOption = wait.until(
              ExpectedConditions.elementToBeClickable(
                      By.xpath("//div[contains(text(),\"45 mins\")]")
              )
      );

      ((JavascriptExecutor) driver)
              .executeScript("arguments[0].scrollIntoView({block: 'center'});", durationOption);

      ((JavascriptExecutor) driver)
              .executeScript("arguments[0].click();", durationOption);

      System.out.println("45 min option selected");

      // Click Next button
      WebElement nextBtN = wait.until(
              ExpectedConditions.elementToBeClickable(
                      By.xpath("//div[contains(text(),\"Next\")]")
              )
      );

      ((JavascriptExecutor) driver)
              .executeScript("arguments[0].scrollIntoView({block: 'center'});", nextBtn);

      ((JavascriptExecutor) driver)
              .executeScript("arguments[0].click();", nextBtn);

      System.out.println("Next clicked");

      // Wait for response
      Thread.sleep(2000);

      // Validate error message should NOT appear
      boolean errorDisplay =
              driver.getPageSource().contains("Please select an event duration");

      if (!errorDisplayed) {
          System.out.println("PASS: No validation error, flow proceeded successfully");
      } else {
          System.out.println("FAIL: Unexpected validation error shown");
      }

        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
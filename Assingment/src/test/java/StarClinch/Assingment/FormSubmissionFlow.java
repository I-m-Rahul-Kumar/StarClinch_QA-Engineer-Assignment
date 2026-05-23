package StarClinch.Assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormSubmissionFlow {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		try {

			// Step 1: Open page
			driver.get("https://starclinch.com/express-booking/");
			driver.manage().window().maximize();

			wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
			System.out.println("Express Booking page loaded");

			// Step 2: Click Reserve Now
			WebElement reserveNow = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//section[@class=\"w-fit mt-6 mb:mt-8 mb-3 mb:mb-8 mx-auto flex justify-center\"]//a")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", reserveNow);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", reserveNow);

			System.out.println("Reserve Now clicked");

			// IMPORTANT WAIT for form load
			Thread.sleep(3000);

			// Step 3: Select 45 mins
			WebElement duration45 = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'45 mins')]")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", duration45);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", duration45);

			System.out.println("45 mins selected");

			// Step 4: Select Budget 4000
			WebElement budget4000 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//div[contains(@class,\"relative flex aspect-square w-full min-w-0 flex-col items-stretch justify-between overflow-visible rounded-full mm:rounded-full p-1 max-[359px]:p-[3px] ms:p-1.5 mm:p-2 sm:p-2 md:p-2.5 lg:p-3 transition-all duration-300 cursor-pointer ring-2 ring-[#8A7DFF] ring-offset-1 sm:ring-offset-2 ring-offset-[#080810] shadow-[0_0_24px_rgba(138,125,255,0.45)]\")]//div[contains(@class,\"flex w-full justify-center\")]")));

			//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", budget4000);

			//((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget4000);
			((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block: 'center'});", budget4000);

	// ⭐ ADD HERE (1.5 sec wait after scroll)
	Thread.sleep(1500);

	((JavascriptExecutor) driver)
	        .executeScript("arguments[0].click();", budget4000);
			System.out.println("Budget 4000 selected");

			// Step 5: Click Next
			WebElement nextBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Next')]")));
			Thread.sleep(3000);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", nextBtn);
			

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextBtn);

			System.out.println("Next clicked - Form submission completed");

			Thread.sleep(3000);

			System.out.println("TEST COMPLETED SUCCESSFULLY");

		} catch (Exception e) {
			System.out.println("Test Failed: " + e.getMessage());
		} finally {
			driver.quit();
		}
	}
}
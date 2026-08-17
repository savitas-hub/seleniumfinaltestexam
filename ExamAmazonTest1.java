package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ExamAmazonA {

	WebDriver driver;
	WebDriverWait wait;


	@BeforeMethod
	public void setUp() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		driver.get("https://www.amazon.in/");
	}

	@Test

	public void laptopSearch() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		SoftAssert s1 = new SoftAssert();

		WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
		search.sendKeys("Laptop" + Keys.ENTER);

		// click HP
		WebElement hp = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@id='brandsRefinements']/descendant::span[text()='HP']/preceding-sibling::div//i")));

		hp.click();

		Thread.sleep(3000);
		WebElement view = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@id='reviewsRefinements']//a[@aria-label='Apply the filter 4 Stars & Up to narrow results']")));
		view.click();
		Thread.sleep(3000);

		List<WebElement> headg = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//div[@data-cy='title-recipe']//h2/span")));

		int count = headg.size();
		System.out.println("number of products-->" + count);

		for (int i = 0; i < count; i++) {
			String text = headg.get(i).getText();
			System.out.println(text);
			Assert.assertTrue(text.contains("HP"), "sorry not HP product");
		}

	}


	@AfterMethod
	public void Down() {

		driver.quit();
	}
}

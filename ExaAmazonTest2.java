package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ExamAmazonTest2 {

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
	public void verifyPriceAscendingOrder() {

		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));

		searchBox.sendKeys("shoes");

		driver.findElement(By.id("nav-search-submit-button")).click();

		WebElement sortDropdown = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Sort by:')]")));

		sortDropdown.click();

		WebElement lowToHigh = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Price: Low to High')]")));

		lowToHigh.click();

		wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.xpath("//div[@data-component-type='s-search-result']")));

		List<WebElement> priceElements = driver.findElements(
				By.xpath("//div[@data-component-type='s-search-result']" + "//span[@class='a-price-whole']"));

		List<Double> actualPrices = new ArrayList<>();

		for (WebElement priceElement : priceElements) {

			String priceText = priceElement.getText();

			priceText = priceText.replace(",", "").replaceAll("[^0-9.]", "");

			if (!priceText.isEmpty()) {

				double price = Double.parseDouble(priceText);

				actualPrices.add(price);

				System.out.println("Product Price: " + price);
			}
		}

		Assert.assertTrue(actualPrices.size() > 0, "No product prices were displayed.");

		List<Double> expectedPrices = new ArrayList<>(actualPrices);

		Collections.sort(expectedPrices);

		Assert.assertEquals(actualPrices, expectedPrices, "Prices are NOT in ascending order.");

		
	}

	
	@AfterMethod
	public void Down() {

		driver.quit();
	}
}

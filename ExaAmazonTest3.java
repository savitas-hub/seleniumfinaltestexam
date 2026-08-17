package testng;


import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
	import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.AssertJUnit;
	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;
	

	public class  ExamAmazonTest3 {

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
	    public void addTwoRemoveOneVerifyOneRemains() {


	        WebElement searchBox = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.id("twotabsearchtextbox")));

	        searchBox.sendKeys("laptop");

	        driver.findElement(By.id("nav-search-submit-button")).click();

	 
	        WebElement firstProduct = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]")));

	        firstProduct.click();

	        WebElement addToCart = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.id("add-to-cart-button")));

	        addToCart.click();


	        searchBox = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                        By.id("twotabsearchtextbox")));

	        searchBox.clear();
	        searchBox.sendKeys("mouse");

	        driver.findElement(By.id("nav-search-submit-button")).click();

	     
	        WebElement secondProduct = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]")));

	        secondProduct.click();

	        addToCart = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.id("add-to-cart-button")));

	        addToCart.click();

	   

	        WebElement cart = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.id("nav-cart")));

	        cart.click();

	        wait.until(ExpectedConditions.urlContains("cart"));

	    

	        int beforeRemove = driver.findElements(
	                By.xpath("//div[contains(@data-name,'Active Items')]//div[@data-asin]"))
	                .size();

	        System.out.println("Products before remove: " + beforeRemove);

	   

	        WebElement deleteButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("(//input[@value='Delete'])[1]")));

	        deleteButton.click();

	    
	        wait.until(ExpectedConditions.stalenessOf(deleteButton));

	    

	        int afterRemove = driver.findElements(
	                By.xpath("//div[contains(@data-name,'Active Items')]//div[@data-asin]"))
	                .size();

	        System.out.println("Products after remove: " + afterRemove);

	        Assert.assertEquals(
	                afterRemove,
	                1,
	                "Expected only one product to remain in the cart.");

	        System.out.println("PASS: Only one product remains in the cart.");
	    }

	
	    }
	


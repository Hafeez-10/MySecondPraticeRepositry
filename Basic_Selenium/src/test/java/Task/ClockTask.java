package Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClockTask {

	public static void main(String[] args) throws InterruptedException {

		//  hi this is comment
		// Testing GitHub commit from Eclipse
		// hello
		//123
		
		// jnckjasbvi
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/timePick/timeClock?sublist=1");

		wait.until(ExpectedConditions.elementToBeClickable(By.id(":r1:")));

		driver.findElement(By.id(":r1:")).click();

		WebElement hour = driver.findElement(By.xpath("//span[@aria-label='6 hours']"));

		wait.until(ExpectedConditions.elementToBeClickable(hour));

		
		Actions act = new Actions(driver);

		act.moveToElement(hour).click().pause(Duration.ofSeconds(2)).perform();

		WebElement min = driver.findElement(By.xpath("//span[@aria-label='30 minutes']"));

		wait.until(ExpectedConditions.elementToBeClickable(min));

		act.moveToElement(min).click().pause(Duration.ofSeconds(2)).perform();

		driver.findElement(By.xpath("//span[contains(text(),'PM')]")).click();

		driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();

		String input = driver.findElement(By.xpath("//input[@placeholder='hh:mm aa']")).getAttribute("value");

		System.out.println(input);
		
		
		

		driver.quit();
	}
}
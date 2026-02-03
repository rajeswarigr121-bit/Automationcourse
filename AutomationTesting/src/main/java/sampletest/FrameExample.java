package sampletest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExample {
	public void frame()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/guru99home/");
		driver.manage().window().maximize();
		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='a077aa5e']"));
		driver.switchTo().frame(iframe);
		WebElement frame = driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
		frame.click();	
	}

	public static void main(String[] args) {
		FrameExample frameexp = new FrameExample();
		frameexp.frame();

	}

}

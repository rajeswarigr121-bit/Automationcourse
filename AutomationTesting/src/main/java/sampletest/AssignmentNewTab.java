package sampletest;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentNewTab {
	WebDriver driver;
	public void newtab() throws AWTException
	{
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		Robot robot = new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_T);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_T);
	}

	public static void main(String[] args) throws AWTException {
		AssignmentNewTab newtab = new AssignmentNewTab();
		newtab.newtab();
		}

}

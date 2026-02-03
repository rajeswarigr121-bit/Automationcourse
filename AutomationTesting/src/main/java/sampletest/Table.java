package sampletest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Table extends Base {
	public void readfulldata()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement tabledata = driver.findElement(By.xpath("//table[@id='dtBasicExample']"));
		System.out.println(tabledata.getText());
	}
	
	public void selectedrowdata()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php"); 
		WebElement rowdata = driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[3]"));
		System.out.println(rowdata.getText());	
	}
	
	public void particulardatainrow()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement particulardatainrow = driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[2]/td[3]"));
		System.out.println(particulardatainrow.getText());
	}
	
	
	public void searchparticularvalue()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		String input = "Tiger Nixon"; //copy any string value from table
		List<WebElement> valuetofind = driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[1]"));
		for(WebElement searchvalue:valuetofind)
		{
			if(searchvalue.getText().equals(input)) //input is from String input
			{
				System.out.println(searchvalue.getText());
			}	
		}
	}
	public void selectedcolumn()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		List<WebElement> selecteddatafromcolum = driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[3]"));
		for(WebElement elements:selecteddatafromcolum)
		{
			System.out.println(elements.getText());
		}
		
	}
	
	public static void main(String[] args) 
	{
		Table table = new Table();
		table.browserInitialization();
		table.readfulldata();
		System.out.println("*"); //to know the readfulldata and selectedrowdata seperately
		table.selectedrowdata();
		System.out.println("*");
		table.particulardatainrow();
		System.out.println("*");
		table.selectedcolumn();
		System.out.println("*");
		table.searchparticularvalue();
		
		
	}

}

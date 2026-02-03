package sampletest;

public class Browsercommands extends Base {
	public void browsercommands()
	{
		String Title = driver.getTitle(); // driver.get = abstract method inside Base class.
		System.out.println(Title);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		String pagesource = driver.getPageSource();
		System.out.println(pagesource);
	}

	public static void main(String[] args) {
		Browsercommands browsercommands = new Browsercommands();
		browsercommands.browserInitialization();
		browsercommands.browsercommands();
	}

}



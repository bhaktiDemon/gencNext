package coreUtilities.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class CommonEvents 
{
	public WebDriver driver;

	public CommonEvents(WebDriver driver) 
	{
		this.driver=driver;
	}

	
	public CommonEvents navigateTo(String url) throws Exception
	{
		
		return null;
	}
	

	public static void highlightElement(WebDriver driver, WebElement element) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Change style to highlight
        Thread.sleep(500);
        js.executeScript("arguments[0].setAttribute('style','border: solid 4px green')", element);
        Thread.sleep(500);
    }


	public static void removeHighlight(WebDriver driver, WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].style.border=''; arguments[0].style.backgroundColor='';", element);

	}
	
}

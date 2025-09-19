package Day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestTase {
public static void main(String[] args) {
//	ChromeDriver driver = new ChromeDriver();
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://demo.opencart.com/");
	 String act_titale=driver.getTitle();
	 if(act_titale.equals("Your Store"))
	 {
		 System.out.println( "test pass");
	 }
	 
	 else
	 {
		 System.out.println( "test fail");
	 }
	 
	 driver.close();
}
}

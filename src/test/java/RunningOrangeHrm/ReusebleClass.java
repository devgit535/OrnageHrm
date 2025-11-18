package RunningOrangeHrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ReusebleClass extends ExecuteTestclass{
	
	public WebElement xp(String h) {
		
		return driver.findElement(By.xpath(pro.getProperty(h)));
	}
	
	public void time(int i) throws InterruptedException {
		
		Thread.sleep(i*1000);
		
	}

}

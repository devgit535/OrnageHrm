package RunningOrangeHrm;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import basepack.Baseclass;

public class ExecuteTestclass extends Baseclass{
	@Test
	public void Testcase() throws InterruptedException, AWTException, IOException {
		ScriptingClass so=new ScriptingClass();
		
		so.login();
		so.add_upadte_delete();
		
	}
  
	
  
}

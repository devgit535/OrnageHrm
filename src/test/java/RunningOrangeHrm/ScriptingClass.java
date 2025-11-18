package RunningOrangeHrm;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class ScriptingClass extends ReusebleClass{

	public void login() {
		driver.get(pro.getProperty("url"));
		xp("inputusxp") .sendKeys(pro.getProperty("username"));
		xp("inputpasstxp").sendKeys(pro.getProperty("password"));
		xp("subxp").click();
	}

	public void addData() throws AWTException, InterruptedException, IOException {
		FileInputStream fn=new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\OrangeHrm_EUD\\src\\data\\java\\datapack\\employeData.xlsx");
		XSSFWorkbook w=new XSSFWorkbook(fn);
		XSSFSheet seet=w.getSheet("empread");
		for (int i=1;i<=seet.getLastRowNum();i++) {
			int thenum= (int)seet.getRow(i).getCell(0).getNumericCellValue();
			String Firstname= seet.getRow(i).getCell(1).getStringCellValue();
			String Lastname= seet.getRow(i).getCell(2).getStringCellValue();
			String Middlename=seet.getRow(i).getCell(3).getStringCellValue();
			String Nickname=seet.getRow(i).getCell(4).getStringCellValue();

			Actions a=new Actions(driver);
			a.moveToElement(xp("mouseover")).perform();
			xp("addclick").click();
			driver.switchTo().frame(xp("iframexp"));
			xp("codexp").clear();
			xp("codexp").sendKeys(String.valueOf(thenum));
			xp("lnamexp").sendKeys(Lastname);
			xp("fnamexp").sendKeys(Firstname);
			xp("midnamexp").sendKeys(Middlename);
			xp("nicnamexp").sendKeys(Nickname);
			a.moveToElement(xp("mschoosefile")).click().perform();

			StringSelection st=new StringSelection("C:\\Users\\dell\\eclipse-workspace\\OrangeHrm_EUD\\empphotos\\"+Firstname+".jpg");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(st, null);
			time(2);
			Robot r=new Robot();
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_V);

			r.keyRelease(KeyEvent.VK_CONTROL);
			r.keyRelease(KeyEvent.VK_V);

			
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
             time(2);
			xp("savexp").click();
			time(2);
			xp("backxp").click();
			driver.switchTo().defaultContent();
		}

	}

	public void edit() throws IOException, InterruptedException {

		FileInputStream fn=new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\OrangeHrm_EUD\\src\\data\\java\\datapack\\employeData.xlsx");
		XSSFWorkbook w=new XSSFWorkbook(fn);
		XSSFSheet seet=w.getSheet("update");

		for (int i=1;i<=seet.getLastRowNum();i++) {

			String FirstEditname=seet.getRow(i).getCell(0).getStringCellValue();

			String Editname=seet.getRow(i).getCell(1).getStringCellValue();
			System.out.println(FirstEditname);
			driver.switchTo().frame(xp("iframexp"));
			driver.findElement(By.partialLinkText(FirstEditname)).click();

			xp("editxp").click();
			xp("editlasttextbox").clear();

			xp("editlasttextbox").sendKeys(Editname);
			time(2);
			xp("editsavebutton").click();
			time(2);
			xp("saveafterback").click();
			driver.switchTo().defaultContent();
		}

	}


  public void delete() {
	  driver.switchTo().frame(xp("iframexp"));
	  xp("aalcheckdel").click();
	  xp("delall").click();
	  driver.switchTo().defaultContent();
  }


	public void add_upadte_delete() throws InterruptedException, AWTException, IOException {
		addData();
		edit();
		delete();
		time(5);
	}


}
package com.practice.automation.day8;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.WindowsPage;
public class WindowTitleTests extends BaseTest { @Test public void childWindowHasExpectedHeading(){WindowsPage p=new WindowsPage(driver); p.open(); String first=driver.getWindowHandle(); p.clickLink(); for(String h:driver.getWindowHandles()) if(!h.equals(first)) driver.switchTo().window(h); Assert.assertEquals(driver.findElement(org.openqa.selenium.By.tagName("h3")).getText(),"New Window");} }

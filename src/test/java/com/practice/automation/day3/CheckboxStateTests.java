package com.practice.automation.day3;
import java.util.List; import org.openqa.selenium.WebElement; import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.CheckboxesPage;
public class CheckboxStateTests extends BaseTest { @Test public void secondCheckboxStartsSelected(){CheckboxesPage p=new CheckboxesPage(driver); p.open(); List<WebElement> b=p.all(); Assert.assertTrue(b.get(1).isSelected());} }

package com.practice.automation.day5;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.DropdownPage;
public class DropdownDefaultTests extends BaseTest { @Test public void firstOptionIsPrompt(){DropdownPage p=new DropdownPage(driver); p.open(); Assert.assertTrue(p.select().getFirstSelectedOption().getText().contains("Please select"));} }

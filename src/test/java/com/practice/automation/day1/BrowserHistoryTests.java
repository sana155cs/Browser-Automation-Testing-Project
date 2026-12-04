package com.practice.automation.day1;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.core.SiteConfig;
public class BrowserHistoryTests extends BaseTest { @Test public void browserCanNavigateToHomeFromDropdown(){driver.get(SiteConfig.page("dropdown")); driver.navigate().to(SiteConfig.BASE_URL); Assert.assertTrue(driver.getCurrentUrl().contains("the-internet.herokuapp.com"));} }
